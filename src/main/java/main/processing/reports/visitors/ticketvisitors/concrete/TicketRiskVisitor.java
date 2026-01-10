package main.processing.reports.visitors.ticketvisitors.concrete;

import main.entities.tickets.types.Bug;
import main.entities.tickets.types.FeatureRequest;
import main.entities.tickets.types.UIFeedback;
import main.processing.Utils;
import main.processing.reports.visitors.ticketvisitors.TicketVisitor;

public class TicketRiskVisitor implements TicketVisitor {
    @Override
    public double visitBug(Bug bug) {
        int frequency       = bug.getFrequency().getValue();
        int severityFactor  = bug.getSeverity().getValue();

        final double maxScore = 12.0;
        double impact = frequency * severityFactor;
        double finalImpact = Utils.calculateFinalImpact(impact, maxScore);

        return Utils.round(finalImpact);
    }

    @Override
    public double visitFeatureRequest(FeatureRequest featureRequest) {
        int businessValue = featureRequest.getBusinessValue().getValue();
        int customerDemand = featureRequest.getCustomerDemand().getValue();

        final double maxScore = 20.0;
        double impact = businessValue + customerDemand;
        double finalImpact = Utils.calculateFinalImpact(impact, maxScore);

        return Utils.round(finalImpact);
    }

    @Override
    public double visitUIFeedback(UIFeedback uiFeedback) {
        int usabilityScore = uiFeedback.getUsabilityScore();
        int businessValue = uiFeedback.getBusinessValue().getValue();

        final double maxScore = 100.0;
        double impact = (11 - usabilityScore) * businessValue;
        double finalImpact = Utils.calculateFinalImpact(impact, maxScore);

        return Utils.round(finalImpact);
    }
}
