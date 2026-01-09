package main.processing.reports.visitors.concrete;

import main.entities.tickets.types.Bug;
import main.entities.tickets.types.FeatureRequest;
import main.entities.tickets.types.UIFeedback;
import main.processing.Utils;
import main.processing.reports.visitors.Visitor;

import java.time.temporal.ChronoUnit;

public class ResolutionEfficiencyVisitor implements Visitor {
    @Override
    public double visitBug(Bug bug) {
        int frequency = bug.getFrequency().getValue();
        int severityFactor = bug.getSeverity().getValue();
        int daysToResolve = (int) ChronoUnit.DAYS.between(bug.getAssignedAt(), bug.getSolvedAt()) + 1;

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
