package main.entities.tickets.builder.concretebuilders;

import lombok.Getter;
import main.entities.comments.Comment;
import main.entities.tickets.Action;
import main.entities.tickets.builder.TicketBuilder;
import main.entities.tickets.types.UIFeedback;
import main.enums.TicketType;
import main.enums.TicketStatus;
import main.enums.Priority;
import main.enums.Expertise;
import main.enums.Impact;

import java.time.LocalDate;
import java.util.List;

/**
 * Defines the UI feedback builder.
 * Used to implement the BUILDER design pattern.
 */
@Getter
public class UIFeedbackBuilder implements TicketBuilder {
    private final UIFeedback feedback = new UIFeedback();

    /**
     * Sets the ticket id.
     * @param id the ticket id.
     */
    @Override
    public void setId(final Integer id) {
        feedback.setId(id);
    }

    /**
     * Sets the ticket type.
     * @param type the ticket type.
     */
    @Override
    public void setType(final TicketType type) {
        feedback.setType(type);
    }

    /**
     * Set the ticket title.
     * @param title the ticket title.
     */
    @Override
    public void setTitle(final String title) {
        feedback.setTitle(title);
    }

    /**
     * Sets the ticket business priority.
     * @param businessPriority the ticket business priority.
     */
    @Override
    public void setBusinessPriority(final Priority businessPriority) {
        feedback.setBusinessPriority(businessPriority);
    }

    /**
     * Sets the ticket status.
     * @param status the ticket status.
     */
    @Override
    public void setStatus(final TicketStatus status) {
        feedback.setStatus(status);
    }

    /**
     * Sets the ticket creation date.
     * @param createdAt the ticket creation date.
     */
    @Override
    public void setCreatedAt(final LocalDate createdAt) {
        feedback.setCreatedAt(createdAt);
    }

    /**
     * Sets the ticket assignation date.
     * @param assignedAt the assignation date.s
     */
    @Override
    public void setAssignedAt(final LocalDate assignedAt) {
        feedback.setAssignedAt(assignedAt);
    }

    /**
     * Sets the ticket resolution date.
     * @param solvedAt the ticket resolution date.
     */
    @Override
    public void setSolvedAt(final LocalDate solvedAt) {
        feedback.setSolvedAt(solvedAt);
    }

    /**
     * Sets the ticket developer.
     * @param assignedTo the ticket developer.
     */
    @Override
    public void setAssignedTo(final String assignedTo) {
        feedback.setAssignedTo(assignedTo);
    }


    /**
     * Sets the ticket reporter.
     * @param reportedBy the ticket reporter.
     */
    @Override
    public void setReportedBy(final String reportedBy) {
        feedback.setReportedBy(reportedBy);
    }


    /**
     * Set the ticket comments.
     * @param comments the ticket comments.
     */
    @Override
    public void setComments(final List<Comment> comments) {
        feedback.setComments(comments);
    }

    /**
     * Sets the ticket expertise area.
     * @param expertiseArea the ticket expertise area.
     */
    @Override
    public void setExpertiseArea(final Expertise expertiseArea) {
        feedback.setExpertiseArea(expertiseArea);
    }

    /**
     * Sets the ticket description.
     * @param description the ticket description.
     */
    @Override
    public void setDescription(final String description) {
        feedback.setDescription(description);
    }

    /**
     * Sets the ticket history.
     * @param actions the ticket history.
     */
    @Override
    public void setActions(final List<Action> actions) {
        feedback.setActions(actions);
    }

    /**
     * Sets the UI feedback element id.
     * @param uiElementId the UI feedback element id.
     */
    public void setUiElementId(final String uiElementId) {
        feedback.setUiElementId(uiElementId);
    }

    /**
     * Sets the UI feedback business value.
     * @param businessValue the UI feedback business value.
     */
    public void setBusinessValue(final Impact businessValue) {
        feedback.setBusinessValue(businessValue);
    }

    /**
     * Sets the UI feedback usability score.
     * @param usabilityScore the UI feedback usability score.
     */
    public void setUsabilityScore(final Integer usabilityScore) {
        feedback.setUsabilityScore(usabilityScore);
    }

    /**
     * Sets the UI feedback screenshot URL.
     * @param screenshotUrl the UI feedback screenshot URL.
     */
    public void setScreenshotUrl(final String screenshotUrl) {
        feedback.setScreenshotUrl(screenshotUrl);
    }

    /**
     * Sets the UI feedback suggested fix.
     * @param suggestedFix the UI feedback suggested fix.
     */
    public void setSuggestedFix(final String suggestedFix) {
        feedback.setSuggestedFix(suggestedFix);
    }
}
