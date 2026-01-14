package main.entities;

import lombok.Getter;
import lombok.Setter;
import main.entities.milestones.Milestone;
import main.entities.milestones.Repartition;
import main.entities.tickets.Action;
import main.entities.tickets.Ticket;
import main.entities.tickets.types.Bug;
import main.entities.tickets.types.FeatureRequest;
import main.entities.tickets.types.UIFeedback;
import main.entities.users.User;
import main.entities.users.types.Developer;
import main.entities.users.types.Manager;
import main.entities.users.types.Reporter;
import main.processing.commands.Command;
import main.processing.exceptions.BaseException;
import main.processing.exceptions.DeniedPermissionsException;
import main.processing.exceptions.InexistentUserException;
import main.enums.Phase;
import main.enums.Role;
import main.enums.MilestoneStatus;
import main.enums.Priority;
import main.enums.TicketStatus;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;
import java.util.stream.Collectors;

/**
 * Defines the application database and its utility methods.
 * Used to implement the SINGLETON design pattern.
 */
@Setter
@Getter
public final class Workflow {
    private static Workflow instance = null;

    private Workflow() { }

    /**
     * Obtains the instance of the database.
     * @return the instance of the database.
     */
    public static Workflow getInstance() {
        if (instance == null) {
            instance = new Workflow();
        }
        return instance;
    }

    public static final int TESTING_PHASE_DURATION = 12;

    private boolean stopped;

    private Phase phase;
    private LocalDate phaseDate;

    private final ArrayList<Ticket> tickets = new ArrayList<>();
    private final ArrayList<Bug> bugs = new ArrayList<>();
    private final ArrayList<FeatureRequest> featureRequests = new ArrayList<>();
    private final ArrayList<UIFeedback> uiFeedbacks = new ArrayList<>();

    private final ArrayList<User> users = new ArrayList<>();
    private final ArrayList<Reporter> reporters = new ArrayList<>();
    private final ArrayList<Developer> developers = new ArrayList<>();
    private final ArrayList<Manager> managers = new ArrayList<>();

    private final ArrayList<Command> commands = new ArrayList<>();

    private final ArrayList<Milestone> milestones = new ArrayList<>();

    /**
     * Resets the database.
     */
    public void reset() {
        stopped = false;
        phase = null;
        phaseDate = null;
        tickets.clear();
        bugs.clear();
        featureRequests.clear();
        uiFeedbacks.clear();
        users.clear();
        reporters.clear();
        developers.clear();
        managers.clear();
        commands.clear();
        milestones.clear();
    }

    /**
     * Checks whether the user has the appropriate permissions to execute the command.
     * @param command the command to be executed.
     * @param user the user that executes the command.
     * @throws DeniedPermissionsException exception thrown when the user doesn't have the permission
     *                                    to execute the command.
     */
    public void checkPermissions(final Command command, final User user)
            throws DeniedPermissionsException {
        List<Role> allowedRoles = command.getAllowedRoles();
        Role userRole = user.getRole();

        if (!allowedRoles.contains(userRole)) {
            String allowedRolesString = allowedRoles.stream()
                    .map(Role::name)
                    .collect(Collectors.joining(", "));

            String message =
                    "The user does not have permission to execute this command: required role "
                    + allowedRolesString
                    + "; user role "
                    + userRole
                    + ".";
            throw new DeniedPermissionsException(message);
        }
    }

    /**
     * Finds the user in the database by his username.
     * @param username the username of the user.
     * @return the user.
     * @throws InexistentUserException exception thrown when the user was not found.
     */
    public User findUser(final String username) throws InexistentUserException {
        return users.stream()
                .filter(user -> user.getUsername().equals(username))
                .findFirst()
                .orElseThrow((Supplier<BaseException>) () ->
                        new InexistentUserException("The user " + username + " does not exist."));
    }

    /**
     * Starts the testing phase.
     * @param timestamp the starting timestamp of the testing phase.
     */
    public void startTestingPhase(final LocalDate timestamp) {
        this.setPhase(Phase.TESTING);
        this.setPhaseDate(timestamp.plusDays(TESTING_PHASE_DURATION));
    }

    /**
     * Updates the current phase.
     * @param timestamp the update timestamp of the current phase.
     */
    public void updatePhase(final LocalDate timestamp) {
        if (this.phase == Phase.TESTING && timestamp.isAfter(phaseDate)) {
            this.phase = Phase.DEVELOPMENT;
            this.phaseDate = null;
        }
    }

    /**
     * Updates the milestones before executing the current command for each timestamp.
     * @param lastTimestamp the last updated timestamp.
     * @param currentTimestamp the current timestamp.
     */
    public void updateMilestones(final LocalDate lastTimestamp,
                                 final LocalDate currentTimestamp) {
        for (LocalDate timestamp = lastTimestamp.plusDays(1);
             timestamp.isBefore(currentTimestamp) || timestamp.isEqual(currentTimestamp);
             timestamp = timestamp.plusDays(1))
        {
            for (Milestone milestone : milestones.reversed()) {
                if (milestone.getStatus() == MilestoneStatus.COMPLETED) {
                    continue;
                }

                this.updateMilestoneDates(milestone, timestamp);

                if (milestone.getIsBlocked()) {
                    continue;
                }

                this.updateMilestoneTickets1(milestone, timestamp);
                this.updateMilestoneTickets2(milestone, timestamp);
                this.checkTickets(milestone, timestamp);
            }
        }

    }

    /**
     * Updates the milestones after executing the current command only for the current timestamp.
     * @param currentTimestamp the current timestamp.
     */
    public void updateMilestones(final LocalDate currentTimestamp) {
        for (Milestone milestone : milestones.reversed()) {
            if (milestone.getStatus() == MilestoneStatus.COMPLETED || milestone.getIsBlocked()) {
                continue;
            }

            if (milestone.getClosedTickets().size() == milestone.getTickets().size()) {
                milestone.setStatus(MilestoneStatus.COMPLETED);

                for (String milestoneName : milestone.getBlockingFor()) {
                    Milestone currentMilestone = this.getMilestones().stream()
                            .filter(m -> m.getName().equals(milestoneName))
                            .findFirst().orElse(null);
                    if (currentMilestone == null) {
                        continue;
                    }

                    if (currentMilestone.getIsBlocked()) {
                        currentMilestone.setIsBlocked(false);

                        if (currentTimestamp.isAfter(currentMilestone.getDueDate())) {
                            for (Integer ticketId : currentMilestone.getTickets()) {
                                Ticket currentTicket = this.getTickets().get(ticketId);
                                if (currentTicket.getStatus().equals(TicketStatus.CLOSED)) {
                                    continue;
                                }

                                currentTicket.setBusinessPriority(Priority.CRITICAL);
                            }

                            currentMilestone.notifySubscribers(
                                    "Milestone " + milestoneName +
                                            " was unblocked after due date. " +
                                            "All active tickets are now CRITICAL."
                            );
                        } else {
                            currentMilestone.notifySubscribers(
                                    "Milestone " + milestoneName +
                                            " is now unblocked as ticket " +
                                            milestone.getClosedTickets().getLast() +
                                            " has been CLOSED."
                            );
                        }

                        this.updateMilestoneTickets2(currentMilestone, currentTimestamp);
                        this.checkTickets(currentMilestone, currentTimestamp);
                    }
                }
            }
        }
    }

    /**
     * Updates the milestone dates.
     * @param milestone the milestone to be updated.
     * @param timestamp the timestamp when the update takes place.
     */
    private void updateMilestoneDates(final Milestone milestone,
                                      final LocalDate timestamp) {
        if (milestone.getDueDate().isBefore(timestamp)) {
            milestone.setDaysUntilDue(0);
            milestone.setOverdueBy(
                    (int) ChronoUnit.DAYS.between(milestone.getDueDate(), timestamp) + 1
            );
        } else {
            milestone.setDaysUntilDue(
                    (int) ChronoUnit.DAYS.between(timestamp, milestone.getDueDate()) + 1
            );
            milestone.setOverdueBy(0);
        }
    }

    /**
     * Updates the tickets inside the milestone every 3 days starting from the creation date.
     * @param milestone the milestone to be updated.
     * @param timestamp the timestamp when the update takes place.
     */
    private void updateMilestoneTickets1(final Milestone milestone,
                                         final LocalDate timestamp) {
        if (ChronoUnit.DAYS.between(milestone.getCreatedAt(), timestamp) % 3 == 0) {
            for (Integer ticketId : milestone.getTickets()) {
                Ticket ticket = this.tickets.get(ticketId);
                if (ticket.getStatus().equals(TicketStatus.CLOSED)) {
                    continue;
                }

                Priority[] values = Priority.values();
                int nextIndex = ticket.getBusinessPriority().ordinal() + 1;
                if (nextIndex >= values.length) {
                    continue;
                }

                ticket.setBusinessPriority(values[nextIndex]);
            }
        }
    }

    /**
     * Updates the tickets inside the milestone the day before the due date.
     * @param milestone the milestone to be updated.
     * @param timestamp the timestamp when the update takes place.
     */
    private void updateMilestoneTickets2(final Milestone milestone,
                                         final LocalDate timestamp) {
        if (ChronoUnit.DAYS.between(timestamp, milestone.getDueDate()) == 1) {
            for (Integer ticketId : milestone.getTickets()) {
                Ticket ticket = this.tickets.get(ticketId);
                if (ticket.getStatus().equals(TicketStatus.CLOSED)) {
                    continue;
                }

                ticket.setBusinessPriority(Priority.CRITICAL);
            }

            milestone.notifySubscribers(
                    "Milestone " + milestone.getName() +
                            " is due tomorrow. All unresolved tickets are now CRITICAL."
            );
        }
    }

    /**
     * Checks and updates the tickets inside a milestone.
     * @param milestone the milestone to be updated.
     * @param timestamp the timestamp when the update takes place.
     */
    private void checkTickets(final Milestone milestone,
                              final LocalDate timestamp) {
        for (Integer ticketId : milestone.getTickets()) {
            Ticket ticket = this.tickets.get(ticketId);
            if (ticket.getStatus().equals(TicketStatus.CLOSED)) { continue; }

            Developer developer = developers.stream()
                    .filter(dev -> dev.getUsername().equals(ticket.getAssignedTo()))
                    .findFirst().orElse(null);

            if (developer == null) {
                continue;
            }

            if (!Developer.PRIORITY_ACCESS.get(developer.getSeniority())
                    .contains(ticket.getBusinessPriority())) {
                TicketStatus oldStatus = ticket.getStatus();
                ticket.setStatus(TicketStatus.OPEN);
                ticket.setAssignedAt(null);
                ticket.setAssignedTo(null);

                if (ticket.getActions().isEmpty() ||
                        !ticket.getActions().getLast().getAction().equals("DE-ASSIGNED")) {
                    ticket.getActions().add(
                            Action.builder()
                                    .action("REMOVED_FROM_DEV")
                                    .by("system")
                                    .fromDeveloper(developer.getUsername())
                                    .timestamp(timestamp)
                                    .build()
                    );
                }

                Repartition currentRepartition = milestone.getRepartition().stream()
                        .filter(rep -> rep.getDeveloper().equals(developer.getUsername()))
                        .findFirst().orElse(null);

                if (currentRepartition == null) {
                    continue;
                }

                currentRepartition.getAssignedTickets().remove(ticketId);
                currentRepartition.getAssignedTickets().sort(Integer::compareTo);
            }
        }
    }
}
