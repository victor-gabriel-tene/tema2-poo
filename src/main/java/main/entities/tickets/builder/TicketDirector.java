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

public class TicketDirector {
    private final CommandInput commandInput;
    private final Workflow workflow;

    public TicketDirector(CommandInput commandInput, Workflow workflow) {
        this.commandInput = commandInput;
        this.workflow = workflow;
    }

    private void makeTicket(TicketBuilder builder) {
        ParamInput params = commandInput.getParams();

        builder.setId(workflow.getTickets().size());
        builder.setType(params.getType());
        builder.setTitle(params.getTitle());
        builder.setBusinessPriority(params.getReportedBy().isEmpty() ?
                Priority.LOW :
                params.getBusinessPriority());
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

    public void makeBug(BugBuilder builder) {
        ParamInput params = commandInput.getParams();

        makeTicket(builder);
        builder.setExpectedBehavior(params.getExpectedBehavior());
        builder.setActualBehavior(params.getActualBehavior());
        builder.setFrequency(params.getFrequency());
        builder.setSeverity(params.getSeverity());
        builder.setEnvironment(params.getEnvironment());
        builder.setErrorCode(params.getErrorCode());
    }

    public void makeFeatureRequest(FeatureRequestBuilder builder) {
        ParamInput params = commandInput.getParams();

        makeTicket(builder);
        builder.setBusinessValue(params.getBusinessValue());
        builder.setCustomerDemand(params.getCustomerDemand());
    }

    public void makeUIFeedback(UIFeedbackBuilder builder) {
        ParamInput params = commandInput.getParams();

        makeTicket(builder);
        builder.setUiElementId(params.getUiElementId());
        builder.setBusinessValue(params.getBusinessValue());
        builder.setUsabilityScore(params.getUsabilityScore());
        builder.setScreenshotUrl(params.getScreenshotUrl());
        builder.setSuggestedFix(params.getSuggestedFix());
    }
}
