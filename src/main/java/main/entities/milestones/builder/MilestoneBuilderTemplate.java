package main.entities.milestones.builder;

import main.entities.milestones.Repartition;
import main.enums.MilestoneStatus;
import main.processing.notifications.Subscriber;

import java.time.LocalDate;
import java.util.List;

/**
 * Defines the milestone builder template.
 * Used to implement the BUILDER design pattern.
 */
public interface MilestoneBuilderTemplate {
    /**
     * Sets the milestone name.
     * @param name the milestone name.
     */
    void setName(String name);

    /**
     * Sets the blocking milestones.
     * @param blockingFor the blocking milestones.
     */
    void setBlockingFor(List<String> blockingFor);

    /**
     * Sets the milestone due date.
     * @param dueDate the milestone due date.
     */
    void setDueDate(LocalDate dueDate);

    /**
     * Sets the milestone creation date.
     * @param createdAt the milestone creation date.
     */
    void setCreatedAt(LocalDate createdAt);

    /**
     * Sets the milestone tickets.
     * @param tickets the milestone tickets.
     */
    void setTickets(List<Integer> tickets);

    /**
     * Sets the milestone assigned developers.
     * @param assignedDevs the milestone assigned developers.
     */
    void setAssignedDevs(List<String> assignedDevs);

    /**
     * Sets the milestone manager.
     * @param createdBy the milestone manager.
     */
    void setCreatedBy(String createdBy);

    /**
     * Sets the milestone status.
     * @param status the milestone status.
     */
    void setStatus(MilestoneStatus status);

    /**
     * Sets the milestone blocking state.
     * @param isBlocked the milestone blocking state.
     */
    void setIsBlocked(boolean isBlocked);

    /**
     * Sets the milestone days until due date.
     * @param daysUntilDue the milestone days until due date.
     */
    void setDaysUntilDue(Integer daysUntilDue);

    /**
     * Sets the milestone overdue days.
     * @param overdueBy the milestone overdue days.
     */
    void setOverdueBy(Integer overdueBy);

    /**
     * Sets the milestone open tickets.
     * @param openTickets the milestone open tickets.
     */
    void setOpenTickets(List<Integer> openTickets);

    /**
     * Sets the milestone closed tickets.
     * @param closedTickets the milestone closed tickets.
     */
    void setClosedTickets(List<Integer> closedTickets);

    /**
     * Sets the milestone completion percentage.
     * @param completionPercentage the milestone completion percentage.
     */
    void setCompletionPercentage(Double completionPercentage);

    /**
     * Sets the milestone repartition.
     * @param repartition the milestone repartition.
     */
    void setRepartition(List<Repartition> repartition);

    /**
     * Sets the milestone subscribers.
     * @param subscribers the milestone subscribers.
     */
    void setSubscribers(List<Subscriber> subscribers);
}
