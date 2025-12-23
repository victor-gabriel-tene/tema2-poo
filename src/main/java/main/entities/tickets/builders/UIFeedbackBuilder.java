package main.entities.tickets.builders;

import lombok.Getter;
import main.entities.tickets.TicketBuilder;
import main.enums.Expertise;
import main.enums.Impact;
import main.enums.Priority;
import main.enums.Status;
import main.entities.tickets.types.UIFeedback;

@Getter
public class UIFeedbackBuilder implements TicketBuilder {
    private final UIFeedback feedback = new UIFeedback();

    @Override
    public void setId(int id) {
        feedback.setId(id);
    }

    @Override
    public void setType(String type) {
        feedback.setType(type);
    }

    @Override
    public void setBusinessPriority(Priority businessPriority) {
        feedback.setBusinessPriority(businessPriority);
    }

    @Override
    public void setStatus(Status status) {
        feedback.setStatus(status);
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
    public void setReportedBy(String reportedBy) {
        feedback.setReportedBy(reportedBy);
    }

    public void setUiElementId(String uiElementId) {
        feedback.setUiElementId(uiElementId);
    }

    public void setBusinessValue(Impact businessValue) {
        feedback.setBusinessValue(businessValue);
    }

    public void setUsabilityScore(int usabilityScore) {
        feedback.setUsabilityScore(usabilityScore);
    }

    public void setScreenshotUrl(String screenshotUrl) {
        feedback.setScreenshotUrl(screenshotUrl);
    }

    public void setSuggestedFix(String suggestedFix) {
        feedback.setSuggestedFix(suggestedFix);
    }
}
