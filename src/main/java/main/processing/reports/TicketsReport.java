package main.processing.reports;

import lombok.Getter;
import lombok.Setter;
import main.entities.Workflow;
import main.entities.tickets.Ticket;
import main.entities.tickets.types.Bug;
import main.entities.tickets.types.FeatureRequest;
import main.entities.tickets.types.UIFeedback;
import main.enums.AppStability;
import main.enums.Priority;
import main.enums.ReportType;
import main.enums.TicketStatus;
import main.processing.Utils;
import main.processing.reports.visitors.ticketvisitors.TicketVisitor;

import java.util.ArrayList;
import java.util.List;

/**
 * Defines a CustomerImpact, TicketRisk or ResolutionEfficiency report.
 */
@Getter
@Setter
public class TicketsReport {
    // the report type
    private ReportType type;

    // common fields
    private int totalTickets;
    private int bugs;
    private int featureRequests;
    private int uiFeedbacks;
    private int lowTickets;
    private int mediumTickets;
    private int highTickets;
    private int criticalTickets;
    private double bugScore;
    private double featureRequestScore;
    private double uiFeedbackScore;

    // ticket-risk report specific fields
    private String bugText;
    private String featureRequestText;
    private String uiFeedbackText;

    // app-stability report specific field
    private AppStability appStability;

    /**
     * Creates the tickets' report.
     * @param type the report type.
     * @param visitor the visitor used to create the report.
     * @param workflow the application database.
     */
    public TicketsReport(final ReportType type, final TicketVisitor visitor,
                         final Workflow workflow) {
        this.type = type;

        List<Ticket> tickets = switch (this.type) {
            case CUSTOMER_IMPACT, TICKET_RISK -> workflow.getTickets().stream()
                    .filter(ticket ->
                            ticket.getStatus().equals(TicketStatus.OPEN)
                                    || ticket.getStatus().equals(TicketStatus.IN_PROGRESS))
                    .toList();
            case RESOLUTION_EFFICIENCY -> workflow.getTickets().stream()
                    .filter(ticket ->
                            ticket.getStatus().equals(TicketStatus.RESOLVED)
                                    || ticket.getStatus().equals(TicketStatus.CLOSED))
                    .toList();
        };

        List<Bug> bugList = switch (this.type) {
            case CUSTOMER_IMPACT, TICKET_RISK -> workflow.getBugs().stream()
                    .filter(bug ->
                            bug.getStatus().equals(TicketStatus.OPEN)
                                    || bug.getStatus().equals(TicketStatus.IN_PROGRESS))
                    .toList();
            case RESOLUTION_EFFICIENCY -> workflow.getBugs().stream()
                    .filter(bug ->
                            bug.getStatus().equals(TicketStatus.RESOLVED)
                                    || bug.getStatus().equals(TicketStatus.CLOSED))
                    .toList();
        };

        List<FeatureRequest> featureRequestList = switch (this.type) {
            case CUSTOMER_IMPACT, TICKET_RISK -> workflow.getFeatureRequests().stream()
                    .filter(featureRequest ->
                            featureRequest.getStatus().equals(TicketStatus.OPEN)
                                    || featureRequest.getStatus().equals(TicketStatus.IN_PROGRESS))
                    .toList();
            case RESOLUTION_EFFICIENCY -> workflow.getFeatureRequests().stream()
                    .filter(featureRequest ->
                            featureRequest.getStatus().equals(TicketStatus.RESOLVED)
                                    || featureRequest.getStatus().equals(TicketStatus.CLOSED))
                    .toList();
        };

        List<UIFeedback> uiFeedbackList = switch (this.type) {
            case CUSTOMER_IMPACT, TICKET_RISK -> workflow.getUiFeedbacks().stream()
                    .filter(uiFeedback ->
                            uiFeedback.getStatus().equals(TicketStatus.OPEN)
                                    || uiFeedback.getStatus().equals(TicketStatus.IN_PROGRESS))
                    .toList();
            case RESOLUTION_EFFICIENCY -> workflow.getUiFeedbacks().stream()
                    .filter(uiFeedback ->
                            uiFeedback.getStatus().equals(TicketStatus.RESOLVED)
                                    || uiFeedback.getStatus().equals(TicketStatus.CLOSED))
                    .toList();
        };

        List<Double> bugScores = new ArrayList<>();
        for (Bug bug : bugList) {
            bugScores.add(bug.accept(visitor));
        }

        List<Double> featureRequestScores = new ArrayList<>();
        for (FeatureRequest featureRequest : featureRequestList) {
            featureRequestScores.add(featureRequest.accept(visitor));
        }

        List<Double> uiFeedbackScores = new ArrayList<>();
        for (UIFeedback uiFeedback : uiFeedbackList) {
            uiFeedbackScores.add(uiFeedback.accept(visitor));
        }

        this.totalTickets = tickets.size();
        this.bugs = bugList.size();
        this.featureRequests = featureRequestList.size();
        this.uiFeedbacks = uiFeedbackList.size();

        this.lowTickets = (int) tickets.stream()
                .filter(t -> t.getBusinessPriority().equals(Priority.LOW))
                .count();
        this.mediumTickets = (int) tickets.stream()
                .filter(t -> t.getBusinessPriority().equals(Priority.MEDIUM))
                .count();
        this.highTickets = (int) tickets.stream()
                .filter(t -> t.getBusinessPriority().equals(Priority.HIGH))
                .count();
        this.criticalTickets = (int) tickets.stream()
                .filter(t -> t.getBusinessPriority().equals(Priority.CRITICAL))
                .count();

        this.bugScore = Utils.round(Utils.calculateAverageImpact(bugScores));
        this.featureRequestScore = Utils.round(Utils.calculateAverageImpact(featureRequestScores));
        this.uiFeedbackScore = Utils.round(Utils.calculateAverageImpact(uiFeedbackScores));

        if (this.type == ReportType.TICKET_RISK) {
            this.bugText = Utils.convertScoreToText(this.bugScore);
            this.featureRequestText = Utils.convertScoreToText(this.featureRequestScore);
            this.uiFeedbackText = Utils.convertScoreToText(this.uiFeedbackScore);
        }
    }
}
