package main.processing.reports.visitors.ticketvisitors.concrete;

import main.entities.tickets.types.Bug;
import main.entities.tickets.types.FeatureRequest;
import main.entities.tickets.types.UIFeedback;
import main.processing.Utils;
import main.processing.reports.visitors.ticketvisitors.TicketVisitor;

import java.time.temporal.ChronoUnit;

/**
 * Defines the ResolutionEfficiency Visitor that is able to compute the resolution efficiency
 * of buys, feature requests and UI feedbacks.
 * Used to implement the VISITOR design pattern.
 */
public class ResolutionEfficiencyVisitor implements TicketVisitor {
    /**
     * Visits a bug.
     * @param bug the visited bug.
     * @return the final impact score.
     */
    @Override
    public double visitBug(final Bug bug) {
        int frequency = bug.getFrequency().getValue();
        int severityFactor = bug.getSeverity().getValue();
        int daysToResolve = (int) ChronoUnit.DAYS.between(bug.getAssignedAt(),
                bug.getSolvedAt()) + 1;

        final double maxScore = 70.0;
        final int value = 10;
        double impact = 1.0 * (frequency + severityFactor) * value / daysToResolve;
        double finalImpact = Utils.calculateFinalImpact(impact, maxScore);

        return Utils.round(finalImpact);
    }

    /**
     * Visits a feature request.
     * @param featureRequest the visited feature request.
     * @return the final impact score.
     */
    @Override
    public double visitFeatureRequest(final FeatureRequest featureRequest) {
        int businessValue = featureRequest.getBusinessValue().getValue();
        int customerDemand = featureRequest.getCustomerDemand().getValue();
        int daysToResolve = (int) ChronoUnit.DAYS.between(featureRequest.getAssignedAt(),
                featureRequest.getSolvedAt()) + 1;

        final double maxScore = 20.0;
        double impact = 1.0 * (businessValue + customerDemand) / daysToResolve;
        double finalImpact = Utils.calculateFinalImpact(impact, maxScore);

        return Utils.round(finalImpact);
    }

    /**
     * Visits an UI feedback.
     * @param uiFeedback the visited UI feedback.
     * @return the final impact score.
     */
    @Override
    public double visitUIFeedback(final UIFeedback uiFeedback) {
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
