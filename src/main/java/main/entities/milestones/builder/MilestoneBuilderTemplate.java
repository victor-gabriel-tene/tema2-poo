package main.entities.milestones.builder;

import main.entities.milestones.Repartition;
import main.enums.MilestoneStatus;
import main.processing.notifications.Subscriber;

import java.time.LocalDate;
import java.util.List;

public interface MilestoneBuilderTemplate {
    void setName(String name);
    void setBlockingFor(List<String> blockingFor);
    void setDueDate(LocalDate dueDate);
    void setCreatedAt(LocalDate createdAt);
    void setTickets(List<Integer> tickets);
    void setAssignedDevs(List<String> assignedDevs);
    void setCreatedBy(String createdBy);
    void setStatus(MilestoneStatus status);
    void setIsBlocked(boolean isBlocked);
    void setDaysUntilDue(Integer daysUntilDue);
    void setOverdueBy(Integer overdueBy);
    void setOpenTickets(List<Integer> openTickets);
    void setClosedTickets(List<Integer> closedTickets);
    void setCompletionPercentage(Double completionPercentage);
    void setRepartition(List<Repartition> repartition);
    void setLastClosedTicketId(Integer lastClosedTicketId);
    void setSubscribers(List<Subscriber> subscribers);
}