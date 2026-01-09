package main.processing.reports;

import lombok.Getter;
import lombok.Setter;
import main.entities.Workflow;
import main.entities.tickets.Ticket;
import main.entities.tickets.types.Bug;
import main.entities.tickets.types.FeatureRequest;
import main.entities.tickets.types.UIFeedback;
import main.enums.Priority;
import main.enums.TicketStatus;
import main.processing.MathUtils;
import main.processing.reports.visitors.Visitor;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class Report {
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

    public Report(Workflow workflow, Visitor visitor) {
        List<Ticket> tickets = workflow.getTickets().stream()
                .filter(ticket -> ticket.getStatus().equals(TicketStatus.OPEN) ||
                        ticket.getStatus().equals(TicketStatus.IN_PROGRESS))
                .toList();

        List<Bug> bugs = workflow.getBugs().stream()
                .filter(bug -> bug.getStatus().equals(TicketStatus.OPEN) ||
                        bug.getStatus().equals(TicketStatus.IN_PROGRESS))
                .toList();

        List<FeatureRequest> featureRequests = workflow.getFeatureRequests().stream()
                .filter(featureRequest -> featureRequest.getStatus().equals(TicketStatus.OPEN) ||
                        featureRequest.getStatus().equals(TicketStatus.IN_PROGRESS))
                .toList();

        List<UIFeedback> uiFeedbacks = workflow.getUiFeedbacks().stream()
                .filter(uiFeedback -> uiFeedback.getStatus().equals(TicketStatus.OPEN) ||
                        uiFeedback.getStatus().equals(TicketStatus.IN_PROGRESS))
                .toList();

        List<Double> bugScores = new ArrayList<>();
        for (Bug bug : bugs) {
            bugScores.add(bug.accept(visitor));
        }

        List<Double> featureRequestScores = new ArrayList<>();
        for (FeatureRequest featureRequest : featureRequests) {
            featureRequestScores.add(featureRequest.accept(visitor));
        }

        List<Double> uiFeedbackScores = new ArrayList<>();
        for (UIFeedback uiFeedback : uiFeedbacks) {
            uiFeedbackScores.add(uiFeedback.accept(visitor));
        }

        this.totalTickets = tickets.size();
        this.bugs = bugs.size();
        this.featureRequests = featureRequests.size();
        this.uiFeedbacks = uiFeedbacks.size();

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

        this.bugScore = MathUtils.calculateAverageImpact(bugScores);
        this.featureRequestScore = MathUtils.calculateAverageImpact(featureRequestScores);
        this.uiFeedbackScore = MathUtils.calculateAverageImpact(uiFeedbackScores);
    }
}
