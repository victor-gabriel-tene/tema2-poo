package main.entities.milestones.builder;

import lombok.Getter;
import main.entities.milestones.Milestone;
import main.entities.milestones.Repartition;
import main.enums.MilestoneStatus;
import main.processing.notifications.Subscriber;

import java.time.LocalDate;
import java.util.List;

/**
 * Defines the milestone builder that is able to set each field of a milestone.
 * Used to implement the BUILDER design pattern.
 */
@Getter
public class MilestoneBuilder implements MilestoneBuilderTemplate {
    private final Milestone milestone = new Milestone();

    /**
     * Sets the milestone name.
     * @param name the milestone name.
     */
    @Override
    public void setName(final String name) {
        milestone.setName(name);
    }

    /**
     * Sets the blocking milestones.
     * @param blockingFor the blocking milestones.
     */
    @Override
    public void setBlockingFor(final List<String> blockingFor) {
        milestone.setBlockingFor(blockingFor);
    }

    /**
     * Sets the milestone due date.
     * @param dueDate the milestone due date.
     */
    @Override
    public void setDueDate(final LocalDate dueDate) {
        milestone.setDueDate(dueDate);
    }

    /**
     * Sets the milestone creation date.
     * @param createdAt the milestone creation date.
     */
    @Override
    public void setCreatedAt(final LocalDate createdAt) {
        milestone.setCreatedAt(createdAt);
    }

    /**
     * Sets the milestone tickets.
     * @param tickets the milestone tickets.
     */
    @Override
    public void setTickets(final List<Integer> tickets) {
        milestone.setTickets(tickets);
    }

    /**
     * Sets the milestone assigned developers.
     * @param assignedDevs the milestone assigned developers.
     */
    @Override
    public void setAssignedDevs(final List<String> assignedDevs) {
        milestone.setAssignedDevs(assignedDevs);
    }

    /**
     * Sets the milestone manager.
     * @param createdBy the milestone manager.
     */
    @Override
    public void setCreatedBy(final String createdBy) {
        milestone.setCreatedBy(createdBy);
    }

    /**
     * Sets the milestone status.
     * @param status the milestone status.
     */
    @Override
    public void setStatus(final MilestoneStatus status) {
        milestone.setStatus(status);
    }

    /**
     * Sets the milestone blocking state.
     * @param isBlocked the milestone blocking state.
     */
    @Override
    public void setIsBlocked(final boolean isBlocked) {
        milestone.setIsBlocked(isBlocked);
    }

    /**
     * Sets the milestone days until due date.
     * @param daysUntilDue the milestone days until due date.
     */
    @Override
    public void setDaysUntilDue(final Integer daysUntilDue) {
        milestone.setDaysUntilDue(daysUntilDue);
    }

    /**
     * Sets the milestone overdue days.
     * @param overdueBy the milestone overdue days.
     */
    @Override
    public void setOverdueBy(final Integer overdueBy) {
        milestone.setOverdueBy(overdueBy);
    }

    /**
     * Sets the milestone open tickets.
     * @param openTickets the milestone open tickets.
     */
    @Override
    public void setOpenTickets(final List<Integer> openTickets) {
        milestone.setOpenTickets(openTickets);
    }

    /**
     * Sets the milestone closed tickets.
     * @param closedTickets the milestone closed tickets.
     */
    @Override
    public void setClosedTickets(final List<Integer> closedTickets) {
        milestone.setClosedTickets(closedTickets);
    }

    /**
     * Sets the milestone completion percentage.
     * @param completionPercentage the milestone completion percentage.
     */
    @Override
    public void setCompletionPercentage(final Double completionPercentage) {
        milestone.setCompletionPercentage(completionPercentage);
    }

    /**
     * Sets the milestone repartition.
     * @param repartition the milestone repartition.
     */
    @Override
    public void setRepartition(final List<Repartition> repartition) {
        milestone.setRepartition(repartition);
    }

    /**
     * Sets the milestone subscribers.
     * @param subscribers the milestone subscribers.
     */
    @Override
    public void setSubscribers(final List<Subscriber> subscribers) {
        for (Subscriber subscriber : subscribers) {
            milestone.subscribe(subscriber);
        }
    }
}
