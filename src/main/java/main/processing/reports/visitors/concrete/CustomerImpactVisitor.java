package main.processing.reports.visitors.concrete;

import main.entities.tickets.types.Bug;
import main.entities.tickets.types.FeatureRequest;
import main.entities.tickets.types.UIFeedback;
import main.processing.MathUtils;
import main.processing.reports.Report;
import main.processing.reports.visitors.Visitor;

public class CustomerImpactVisitor implements Visitor {
    @Override
    public double visitBug(Bug bug) {
        int frequency           = bug.getFrequency().getValue();
        int businessPriority    = bug.getBusinessPriority().getValue();
        int severityFactor      = bug.getSeverity().getValue();

        final double maxScore = 48.0;
        double impact = frequency * businessPriority * severityFactor;
        double finalImpact = MathUtils.calculateFinalImpact(impact, maxScore);

        return MathUtils.round(finalImpact);
    }

    @Override
    public double visitFeatureRequest(FeatureRequest featureRequest) {
        int businessValue   = featureRequest.getBusinessValue().getValue();
        int customerDemand  = featureRequest.getCustomerDemand().getValue();

        final double maxScore = 100.0;
        double impact = businessValue * customerDemand;
        double finalImpact = MathUtils.calculateFinalImpact(impact, maxScore);

        return MathUtils.round(finalImpact);
    }

    @Override
    public double visitUIFeedback(UIFeedback uiFeedback) {
        int businessValue = uiFeedback.getBusinessValue().getValue();
        int usabilityScore = uiFeedback.getUsabilityScore();

        final double maxScore = 100.0;
        double impact = businessValue * usabilityScore;
        double finalImpact = MathUtils.calculateFinalImpact(impact, maxScore);

        return MathUtils.round(finalImpact);
    }
}
