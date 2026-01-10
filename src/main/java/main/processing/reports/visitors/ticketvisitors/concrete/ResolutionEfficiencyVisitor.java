package main.processing.reports.visitors.ticketvisitors.concrete;

import main.entities.tickets.types.Bug;
import main.entities.tickets.types.FeatureRequest;
import main.entities.tickets.types.UIFeedback;
import main.processing.Utils;
import main.processing.reports.visitors.ticketvisitors.TicketVisitor;

import java.time.temporal.ChronoUnit;

public class ResolutionEfficiencyVisitor implements TicketVisitor {
    @Override
    public double visitBug(Bug bug) {
        int frequency = bug.getFrequency().getValue();
        int severityFactor = bug.getSeverity().getValue();
        int daysToResolve = (int) ChronoUnit.DAYS.between(bug.getAssignedAt(), bug.getSolvedAt()) + 1;

        // TODO: Atenție! daysToResolve = numărul de zile dintre assignedAt și data la care tichetul a fost marcat ultima dată ca RESOLVED sau CLOSED.

        final double maxScore = 70.0;
        double impact = 1.0 * (frequency + severityFactor) * 10 / daysToResolve;
        double finalImpact = Utils.calculateFinalImpact(impact, maxScore);

        return Utils.round(finalImpact);
    }

    @Override
    public double visitFeatureRequest(FeatureRequest featureRequest) {
        int businessValue = featureRequest.getBusinessValue().getValue();
        int customerDemand = featureRequest.getCustomerDemand().getValue();
        int daysToResolve = (int) ChronoUnit.DAYS.between(featureRequest.getAssignedAt(),
                featureRequest.getSolvedAt()) + 1;

        final double maxScore = 20.0;
        double impact = 1.0 * (businessValue + customerDemand) / daysToResolve;
        double finalImpact = Utils.calculateFinalImpact(impact, maxScore);

        return Utils.round(finalImpact);
    }

    @Override
    public double visitUIFeedback(UIFeedback uiFeedback) {
        int usabilityScore = uiFeedback.getUsabilityScore();
        int businessValue = uiFeedback.getBusinessValue().getValue();
        int daysToResolve = (int) ChronoUnit.DAYS.between(uiFeedback.getAssignedAt(),
                uiFeedback.getSolvedAt()) + 1;

        final double maxScore = 20.0;
        double impact = 1.0 * (usabilityScore + businessValue) / daysToResolve;
        double finalImpact = Utils.calculateFinalImpact(impact, maxScore);

        return Utils.round(finalImpact);
    }
}
