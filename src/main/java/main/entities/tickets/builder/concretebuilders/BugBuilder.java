package main.entities.tickets.builder.concretebuilders;

import lombok.Getter;
import main.entities.comments.Comment;
import main.entities.tickets.Action;
import main.entities.tickets.builder.TicketBuilder;
import main.enums.*;
import main.entities.tickets.types.Bug;

import java.time.LocalDate;
import java.util.List;

@Getter
public class BugBuilder implements TicketBuilder {
    private final Bug bug = new Bug();

    @Override
    public void setId(Integer id) {
        bug.setId(id);
    }

    @Override
    public void setType(TicketType type) {
        bug.setType(type);
    }

    @Override
    public void setTitle(String title) {
        bug.setTitle(title);
    }

    @Override
    public void setBusinessPriority(Priority businessPriority) {
        bug.setBusinessPriority(businessPriority);
    }

    @Override
    public void setStatus(TicketStatus status) {
        bug.setStatus(status);
    }

    @Override
    public void setCreatedAt(LocalDate createdAt) {
        bug.setCreatedAt(createdAt);
    }

    @Override
    public void setAssignedAt(LocalDate assignedAt) {
        bug.setAssignedAt(assignedAt);
    }

    @Override
    public void setSolvedAt(LocalDate solvedAt) {
        bug.setSolvedAt(solvedAt);
    }

    @Override
    public void setAssignedTo(String assignedTo) {
        bug.setAssignedTo(assignedTo);
    }

    @Override
    public void setReportedBy(String reportedBy) {
        bug.setReportedBy(reportedBy);
    }

    @Override
    public void setComments(List<Comment> comments) {
        bug.setComments(comments);
    }

    @Override
    public void setExpertiseArea(Expertise expertiseArea) {
        bug.setExpertiseArea(expertiseArea);
    }

    @Override
    public void setDescription(String description) {
        bug.setDescription(description);
    }

    @Override
    public void setActions(List<Action> actions) {
        bug.setActions(actions);
    }

    public void setExpectedBehavior(String expectedBehavior) {
        bug.setExpectedBehavior(expectedBehavior);
    }

    public void setActualBehavior(String actualBehavior) {
        bug.setActualBehavior(actualBehavior);
    }

    public void setFrequency(Frequency frequency) {
        bug.setFrequency(frequency);
    }

    public void setSeverity(Severity severity) {
        bug.setSeverity(severity);
    }

    public void setEnvironment(String environment) {
        bug.setEnvironment(environment);
    }

    public void setErrorCode(Integer errorCode) {
        bug.setErrorCode(errorCode);
    }
}
