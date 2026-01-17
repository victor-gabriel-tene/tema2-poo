package main.entities.milestones.builder;

import fileio.CommandInput;
import main.entities.Workflow;
import main.entities.milestones.Milestone;
import main.entities.milestones.Repartition;
import main.entities.users.types.Developer;
import main.enums.MilestoneStatus;
import main.enums.TicketStatus;
import main.processing.Utils;
import main.processing.notifications.Subscriber;

import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Defines the milestone director that is able to make a milestone.
 * Used to implement the BUILDER design pattern.
 */
public class MilestoneDirector {
    private final MilestoneBuilder builder;
    private final Workflow workflow;
    private final CommandInput commandInput;

    public MilestoneDirector(final MilestoneBuilder builder, final Workflow workflow,
                             final CommandInput commandInput) {
        this.builder = builder;
        this.workflow = workflow;
        this.commandInput = commandInput;
    }

    /**
     * Builds a milestone
     */
    public void makeMilestone() {
        for (String milestoneName : commandInput.getBlockingFor()) {
            Milestone milestone = workflow.getMilestones().stream()
                    .filter(m -> m.getName().equals(milestoneName))
                    .findFirst().orElse(null);
            if (milestone == null) {
                continue;
            }
            milestone.setIsBlocked(true);
        }

        builder.setName(commandInput.getName());
        builder.setBlockingFor(commandInput.getBlockingFor());
        builder.setDueDate(commandInput.getDueDate());
        builder.setCreatedAt(commandInput.getTimestamp());
        builder.setTickets(commandInput.getTickets());
        builder.setAssignedDevs(commandInput.getAssignedDevs());
        builder.setCreatedBy(commandInput.getUsername());
        builder.setStatus(MilestoneStatus.ACTIVE);
        builder.setIsBlocked(false);

        if (commandInput.getDueDate().isBefore(commandInput.getTimestamp())) {
            builder.setDaysUntilDue(0);
            builder.setOverdueBy(
                    (int) ChronoUnit.DAYS
                            .between(commandInput.getDueDate(), commandInput.getTimestamp()) + 1
            );
        } else {
            builder.setDaysUntilDue(
                    (int) ChronoUnit.DAYS
                            .between(commandInput.getTimestamp(), commandInput.getDueDate()) + 1
            );
            builder.setOverdueBy(0);
        }

        builder.setOpenTickets(commandInput.getTickets().stream()
                .filter(id -> workflow.getTickets().get(id).getStatus()
                        .equals(TicketStatus.OPEN))
                .collect(Collectors.toCollection(ArrayList::new))
        );

        builder.setClosedTickets(commandInput.getTickets().stream()
                .filter(id -> workflow.getTickets().get(id).getStatus()
                        .equals(TicketStatus.CLOSED))
                .collect(Collectors.toCollection(ArrayList::new))
        );

        builder.setCompletionPercentage(Utils.round(
                (double) builder.getMilestone().getClosedTickets().size()
                        / builder.getMilestone().getTickets().size())
        );

        final List<Repartition> repartitions = new ArrayList<>();
        for (String developer : commandInput.getAssignedDevs()) {
            Repartition repartition = new Repartition(developer, commandInput.getTickets().stream()
                    .filter(id -> developer.equals(workflow.getTickets().get(id).getAssignedTo()))
                    .collect(Collectors.toCollection(ArrayList::new))
            );
            repartitions.add(repartition);
        }
        repartitions.sort(Comparator
                .comparingInt((Repartition repartition) -> repartition.getAssignedTickets().size())
                .thenComparing(Repartition::getDeveloper)
        );

        builder.setRepartition(repartitions);

        final List<Subscriber> subscribers = new ArrayList<>();
        for (String developerName : commandInput.getAssignedDevs()) {
            Developer developer = workflow.getDevelopers().stream()
                    .filter(dev -> dev.getUsername().equals(developerName))
                    .findFirst().orElse(null);
            if (developer == null) {
                return;
            }

            subscribers.add(developer);
        }

        builder.setSubscribers(subscribers);
    }
}
