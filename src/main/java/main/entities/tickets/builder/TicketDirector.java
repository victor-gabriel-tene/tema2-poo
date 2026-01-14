package main.entities.tickets.builder;

import fileio.CommandInput;
import fileio.ParamInput;
import main.entities.Workflow;
import main.entities.tickets.builder.concretebuilders.BugBuilder;
import main.entities.tickets.builder.concretebuilders.FeatureRequestBuilder;
import main.entities.tickets.builder.concretebuilders.UIFeedbackBuilder;
import main.enums.Priority;
import main.enums.TicketStatus;

import java.util.ArrayList;

/**
 * Defines the ticket director that is able to make any ticket type.
 * Used to implement the BUILDER design pattern.
 */
public class TicketDirector {
    private final CommandInput commandInput;
    private final Workflow workflow;

    public TicketDirector(final CommandInput commandInput, final Workflow workflow) {
        this.commandInput = commandInput;
        this.workflow = workflow;
    }

    /**
     * Builds a ticket.
     * @param builder the ticket builder.
     */
    private void makeTicket(final TicketBuilder builder) {
        ParamInput params = commandInput.getParams();

        builder.setId(workflow.getTickets().size());
        builder.setType(params.getType());
        builder.setTitle(params.getTitle());
        builder.setBusinessPriority(params.getReportedBy().isEmpty()
                ? Priority.LOW : params.getBusinessPriority());
        builder.setStatus(TicketStatus.OPEN);
        builder.setCreatedAt(commandInput.getTimestamp());
        builder.setAssignedAt(null);
        builder.setSolvedAt(null);
        builder.setAssignedTo(null);
        builder.setReportedBy(params.getReportedBy());
        builder.setComments(new ArrayList<>());
        builder.setExpertiseArea(params.getExpertiseArea());
        builder.setDescription(params.getDescription());
        builder.setActions(new ArrayList<>());
    }

    /**
     * Builds a bug.
     * @param builder the bug builder.
     */
    public void makeBug(final BugBuilder builder) {
        ParamInput params = commandInput.getParams();

        makeTicket(builder);
        builder.setExpectedBehavior(params.getExpectedBehavior());
        builder.setActualBehavior(params.getActualBehavior());
        builder.setFrequency(params.getFrequency());
        builder.setSeverity(params.getSeverity());
        builder.setEnvironment(params.getEnvironment());
        builder.setErrorCode(params.getErrorCode());
    }

    /**
     * Builds a feature request.
     * @param builder the feature request builder.
     */
    public void makeFeatureRequest(final FeatureRequestBuilder builder) {
        ParamInput params = commandInput.getParams();

        makeTicket(builder);
        builder.setBusinessValue(params.getBusinessValue());
        builder.setCustomerDemand(params.getCustomerDemand());
    }

    /**
     * Builds an UI feedback.
     * @param builder the UI feedback builder.
     */
    public void makeUIFeedback(final UIFeedbackBuilder builder) {
        ParamInput params = commandInput.getParams();

        makeTicket(builder);
        builder.setUiElementId(params.getUiElementId());
        builder.setBusinessValue(params.getBusinessValue());
        builder.setUsabilityScore(params.getUsabilityScore());
        builder.setScreenshotUrl(params.getScreenshotUrl());
        builder.setSuggestedFix(params.getSuggestedFix());
    }
}
