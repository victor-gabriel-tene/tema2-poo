package main.entities.tickets.builder.concretebuilders;

import lombok.Getter;
import main.entities.comments.Comment;
import main.entities.tickets.Action;
import main.entities.tickets.builder.TicketBuilder;
import main.entities.tickets.types.Bug;
import main.enums.TicketType;
import main.enums.TicketStatus;
import main.enums.Priority;
import main.enums.Severity;
import main.enums.Expertise;
import main.enums.Frequency;

import java.time.LocalDate;
import java.util.List;

/**
 * Defines the bug builder.
 * Used to implement the BUILDER design pattern.
 */
@Getter
public class BugBuilder implements TicketBuilder {
    private final Bug bug = new Bug();

    /**
     * Sets the ticket id.
     * @param id the ticket id.
     */
    @Override
    public void setId(final Integer id) {
        bug.setId(id);
    }

    /**
     * Sets the ticket type.
     * @param type the ticket type.
     */
    @Override
    public void setType(final TicketType type) {
        bug.setType(type);
    }

    /**
     * Set the ticket title.
     * @param title the ticket title.
     */
    @Override
    public void setTitle(final String title) {
        bug.setTitle(title);
    }

    /**
     * Sets the ticket business priority.
     * @param businessPriority the ticket business priority.
     */
    @Override
    public void setBusinessPriority(final Priority businessPriority) {
        bug.setBusinessPriority(businessPriority);
    }

    /**
     * Sets the ticket status.
     * @param status the ticket status.
     */
    @Override
    public void setStatus(final TicketStatus status) {
        bug.setStatus(status);
    }

    /**
     * Sets the ticket creation date.
     * @param createdAt the ticket creation date.
     */
    @Override
    public void setCreatedAt(final LocalDate createdAt) {
        bug.setCreatedAt(createdAt);
    }

    /**
     * Sets the ticket assignation date.
     * @param assignedAt the assignation date.s
     */
    @Override
    public void setAssignedAt(final LocalDate assignedAt) {
        bug.setAssignedAt(assignedAt);
    }

    /**
     * Sets the ticket resolution date.
     * @param solvedAt the ticket resolution date.
     */
    @Override
    public void setSolvedAt(final LocalDate solvedAt) {
        bug.setSolvedAt(solvedAt);
    }

    /**
     * Sets the ticket developer.
     * @param assignedTo the ticket developer.
     */
    @Override
    public void setAssignedTo(final String assignedTo) {
        bug.setAssignedTo(assignedTo);
    }

    /**
     * Sets the ticket reporter.
     * @param reportedBy the ticket reporter.
     */
    @Override
    public void setReportedBy(final String reportedBy) {
        bug.setReportedBy(reportedBy);
    }

    /**
     * Set the ticket comments.
     * @param comments the ticket comments.
     */
    @Override
    public void setComments(final List<Comment> comments) {
        bug.setComments(comments);
    }

    /**
     * Sets the ticket expertise area.
     * @param expertiseArea the ticket expertise area.
     */
    @Override
    public void setExpertiseArea(final Expertise expertiseArea) {
        bug.setExpertiseArea(expertiseArea);
    }

    /**
     * Sets the ticket description.
     * @param description the ticket description.
     */
    @Override
    public void setDescription(final String description) {
        bug.setDescription(description);
    }

    /**
     * Sets the ticket history.
     * @param actions the ticket history.
     */
    @Override
    public void setActions(final List<Action> actions) {
        bug.setActions(actions);
    }

    /**
     * Sets the bug expected behavior.
     * @param expectedBehavior the bug expected behavior.
     */
    public void setExpectedBehavior(final String expectedBehavior) {
        bug.setExpectedBehavior(expectedBehavior);
    }

    /**
     * Sets the bug actual behavior.
     * @param actualBehavior the bug actual behavior.
     */
    public void setActualBehavior(final String actualBehavior) {
        bug.setActualBehavior(actualBehavior);
    }

    /**
     * Sets the bug frequency.
     * @param frequency the bug frequency.
     */
    public void setFrequency(final Frequency frequency) {
        bug.setFrequency(frequency);
    }

    /**
     * Sets the bug severity.
     * @param severity the bug severity.
     */
    public void setSeverity(final Severity severity) {
        bug.setSeverity(severity);
    }

    /**
     * Sets the bug environment.
     * @param environment the bug environment.
     */
    public void setEnvironment(final String environment) {
        bug.setEnvironment(environment);
    }

    /**
     * Sets the bug error code.
     * @param errorCode the bug error code.
     */
    public void setErrorCode(final Integer errorCode) {
        bug.setErrorCode(errorCode);
    }
}
