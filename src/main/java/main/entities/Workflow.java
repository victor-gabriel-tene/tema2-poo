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
import main.enums.*;
import main.processing.commands.Command;
import main.processing.exceptions.BaseException;
import main.processing.exceptions.DeniedPermissionsException;
import main.processing.exceptions.InexistentUserException;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;
import java.util.stream.Collectors;

@Setter
@Getter
public class Workflow {
    private static Workflow INSTANCE = null;

    private Workflow() {}

    public static Workflow getInstance() {
        if (INSTANCE == null) {
            INSTANCE = new Workflow();
        }
        return INSTANCE;
    }

    public static final int TESTING_PHASE_DURATION = 12;

    private boolean stopped;

    private Phase phase;
    private LocalDate phaseStart;
    private LocalDate phaseEnd;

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

    public static Double round(Double n) {
        return Math.round(n * 100.0) / 100.0;
    }

    public void reset() {
        stopped = false;
        phase = null;
        phaseStart = null;
        phaseEnd = null;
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

    public void checkPermissions(Command command, User user) throws DeniedPermissionsException {
        List<Role> allowedRoles = command.getAllowedRoles();
        Role userRole = user.getRole();

        if (!allowedRoles.contains(userRole)) {
            String allowedRolesString = allowedRoles.stream()
                    .map(Role::name)
                    .collect(Collectors.joining(", "));

            String message = "The user does not have permission to execute this command: required role "
                    + allowedRolesString
                    + "; user role "
                    + String.valueOf(userRole)
                    + ".";
            throw new DeniedPermissionsException(message);
        }
    }

    public User findUser(String username) throws InexistentUserException {
        return users.stream()
                .filter(user -> user.getUsername().equals(username))
                .findFirst()
                .orElseThrow((Supplier<BaseException>) () -> new InexistentUserException(username));
    }

    public void updatePhase(LocalDate timestamp) {
        if (this.phase == Phase.TESTING && timestamp.isAfter(phaseEnd)) {
            this.phase = Phase.DEVELOPMENT;
            this.phaseStart = timestamp;
            this.phaseEnd = null;
        }
    }

    public void updateMilestones(LocalDate lastTimestamp, LocalDate currentTimestamp) {
        for (LocalDate timestamp = lastTimestamp.plusDays(1);
             timestamp.isBefore(currentTimestamp) || timestamp.isEqual(currentTimestamp);
             timestamp = timestamp.plusDays(1))
        {
            for (Milestone milestone : milestones.reversed()) {
                if (milestone.getStatus() == MilestoneStatus.COMPLETED) {
                    continue;
                }

                if (milestone.getClosedTickets().size() == milestone.getTickets().size()) {
                    milestone.setStatus(MilestoneStatus.COMPLETED);

                    for (String milestoneName : milestone.getBlockingFor()) {
                        Milestone currentMilestone = milestones.stream()
                                .filter(m -> m.getName().equals(milestoneName))
                                .findFirst().orElse(null);
                        if (currentMilestone == null) {
                            continue;
                        }

                        if (currentMilestone.getIsBlocked()) {
                            if (timestamp.isAfter(currentMilestone.getDueDate())) {
                                for (Integer ticketId : milestone.getTickets()) {
                                    Ticket ticket = this.tickets.get(ticketId);
                                    ticket.setBusinessPriority(Priority.CRITICAL);
                                }

                                // TODO: devs receive a special notification
                                currentMilestone.notifySubscribers(
                                        "Milestone " + milestoneName +
                                                "was unblocked after due date. " +
                                                "All active tickets are now CRITICAL."
                                );
                            }
                            currentMilestone.setIsBlocked(false);

                            currentMilestone.notifySubscribers(
                                    "Milestone " + milestoneName +
                                    " is now unblocked as ticket " + milestone.getClosedTickets().getLast() +
                                    " has been CLOSED."
                            );
                        }
                    }

                    continue;
                }
                milestone.setStatus(MilestoneStatus.ACTIVE);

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

                if (milestone.getIsBlocked()) {
                    continue;
                }

                if (ChronoUnit.DAYS.between(milestone.getCreatedAt(), timestamp) % 3 == 0) {
                    for (Integer ticketId : milestone.getTickets()) {
                        Ticket ticket = this.tickets.get(ticketId);

                        Priority[] values = Priority.values();
                        int nextIndex = ticket.getBusinessPriority().ordinal() + 1;
                        if (nextIndex >= values.length) {
                            continue;
                        }

                        ticket.setBusinessPriority(values[nextIndex]);
                    }
                }

                if (ChronoUnit.DAYS.between(timestamp, milestone.getDueDate()) == 1) {
                    for (Integer ticketId : milestone.getTickets()) {
                        Ticket ticket = this.tickets.get(ticketId);
                        ticket.setBusinessPriority(Priority.CRITICAL);

                        // TODO: devs receive notification
                        milestone.notifySubscribers(
                                "Milestone " + milestone.getName() +
                                        "is due tomorrow. All unresolved tickets are now CRITICAL."
                        );
                    }
                }

                for (Integer ticketId : milestone.getTickets()) {
                    Ticket ticket = this.tickets.get(ticketId);
                    Developer developer = developers.stream()
                            .filter(dev -> dev.getUsername().equals(ticket.getAssignedTo()))
                            .findFirst().orElse(null);

                    if (developer == null) {
                        continue;
                    }

                    if (!Developer.priorityAccess.get(developer.getSeniority()).contains(ticket.getBusinessPriority())) {
                        TicketStatus oldStatus = ticket.getStatus();
                        ticket.setStatus(TicketStatus.OPEN);
                        ticket.setAssignedAt(null);
                        ticket.setAssignedTo(null);
                        ticket.getActions().add(
                                Action.builder()
                                        .action("STATUS_CHANGED")
                                        .fromStatus(oldStatus)
                                        .toStatus(ticket.getStatus())
                                        .by(developer.getUsername())
                                        .timestamp(timestamp)
                                        .build()
                        );
                        ticket.getActions().add(
                                Action.builder()
                                        .action("REMOVED_FROM_DEV")
                                        .by("system")
                                        .fromDeveloper(developer.getUsername())
                                        .timestamp(timestamp)
                                        .build()
                        );

                        milestone.getOpenTickets().add(ticketId);
                        Repartition currentRepartition = milestone.getRepartition().stream()
                                .filter(rep -> rep.getDeveloper().equals(developer.getUsername()))
                                .findFirst().orElse(null);

                        if (currentRepartition == null) {
                            continue;
                        }

                        currentRepartition.getAssignedTickets().remove(ticketId);
                    }
                }
            }
        }
    }
}
