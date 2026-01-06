package main.entities.tickets.builder.concretebuilders;

import lombok.Getter;
import main.entities.comments.Comment;
import main.entities.tickets.Action;
import main.entities.tickets.builder.TicketBuilder;
import main.enums.*;
import main.entities.tickets.types.UIFeedback;

import java.time.LocalDate;
import java.util.List;

@Getter
public class UIFeedbackBuilder implements TicketBuilder {
    private final UIFeedback feedback = new UIFeedback();

    @Override
    public void setId(Integer id) {
        feedback.setId(id);
    }

    @Override
    public void setType(TicketType type) {
        feedback.setType(type);
    }

    @Override
    public void setTitle(String title) {
        feedback.setTitle(title);
    }

    @Override
    public void setBusinessPriority(Priority businessPriority) {
        feedback.setBusinessPriority(businessPriority);
    }

    @Override
    public void setStatus(TicketStatus status) {
        feedback.setStatus(status);
    }

    @Override
    public void setCreatedAt(LocalDate createdAt) {
        feedback.setCreatedAt(createdAt);
    }

    @Override
    public void setAssignedAt(LocalDate assignedAt) {
        feedback.setAssignedAt(assignedAt);
    }

    @Override
    public void setSolvedAt(LocalDate solvedAt) {
        feedback.setSolvedAt(solvedAt);
    }

    @Override
    public void setAssignedTo(String assignedTo) {
        feedback.setAssignedTo(assignedTo);
    }

    @Override
    public void setReportedBy(String reportedBy) {
        feedback.setReportedBy(reportedBy);
    }

    @Override
    public void setComments(List<Comment> comments) {
        feedback.setComments(comments);
    }

    @Override
    public void setExpertiseArea(Expertise expertiseArea) {
        feedback.setExpertiseArea(expertiseArea);
    }

    @Override
    public void setDescription(String description) {
        feedback.setDescription(description);
    }

    @Override
    public void setActions(List<Action> actions) {
        feedback.setActions(actions);
    }

    public void setUiElementId(String uiElementId) {
        feedback.setUiElementId(uiElementId);
    }

    public void setBusinessValue(Impact businessValue) {
        feedback.setBusinessValue(businessValue);
    }

    public void setUsabilityScore(Integer usabilityScore) {
        feedback.setUsabilityScore(usabilityScore);
    }

    public void setScreenshotUrl(String screenshotUrl) {
        feedback.setScreenshotUrl(screenshotUrl);
    }

    public void setSuggestedFix(String suggestedFix) {
        feedback.setSuggestedFix(suggestedFix);
    }
}
