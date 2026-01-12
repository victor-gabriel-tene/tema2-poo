package main.entities.milestones.builder;

import lombok.Getter;
import main.entities.milestones.Milestone;
import main.entities.milestones.Repartition;
import main.enums.MilestoneStatus;
import main.processing.notifications.Subscriber;

import java.time.LocalDate;
import java.util.List;

@Getter
public class MilestoneBuilder implements MilestoneBuilderTemplate {
    private final Milestone milestone = new Milestone();

    @Override
    public void setName(String name) {
        milestone.setName(name);
    }

    @Override
    public void setBlockingFor(List<String> blockingFor) {
        milestone.setBlockingFor(blockingFor);
    }

    @Override
    public void setDueDate(LocalDate dueDate) {
        milestone.setDueDate(dueDate);
    }

    @Override
    public void setCreatedAt(LocalDate createdAt) {
        milestone.setCreatedAt(createdAt);
    }

    @Override
    public void setTickets(List<Integer> tickets) {
        milestone.setTickets(tickets);
    }

    @Override
    public void setAssignedDevs(List<String> assignedDevs) {
        milestone.setAssignedDevs(assignedDevs);
    }

    @Override
    public void setCreatedBy(String createdBy) {
        milestone.setCreatedBy(createdBy);
    }

    @Override
    public void setStatus(MilestoneStatus status) {
        milestone.setStatus(status);
    }

    @Override
    public void setIsBlocked(boolean isBlocked) {
        milestone.setIsBlocked(isBlocked);
    }

    @Override
    public void setDaysUntilDue(Integer daysUntilDue) {
        milestone.setDaysUntilDue(daysUntilDue);
    }

    @Override
    public void setOverdueBy(Integer overdueBy) {
        milestone.setOverdueBy(overdueBy);
    }

    @Override
    public void setOpenTickets(List<Integer> openTickets) {
        milestone.setOpenTickets(openTickets);
    }

    @Override
    public void setClosedTickets(List<Integer> closedTickets) {
        milestone.setClosedTickets(closedTickets);
    }

    @Override
    public void setCompletionPercentage(Double completionPercentage) {
        milestone.setCompletionPercentage(completionPercentage);
    }

    @Override
    public void setRepartition(List<Repartition> repartition) {
        milestone.setRepartition(repartition);
    }

    @Override
    public void setLastClosedTicketId(Integer lastClosedTicketId) {
        milestone.setLastClosedTicketId(lastClosedTicketId);
    }

    @Override
    public void setSubscribers(List<Subscriber> subscribers) {
        for (Subscriber subscriber : subscribers) {
            milestone.subscribe(subscriber);
        }
    }
}
