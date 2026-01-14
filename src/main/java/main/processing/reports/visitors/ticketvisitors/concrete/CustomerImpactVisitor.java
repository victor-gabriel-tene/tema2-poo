package main.processing.reports.visitors.ticketvisitors.concrete;

import main.entities.tickets.types.Bug;
import main.entities.tickets.types.FeatureRequest;
import main.entities.tickets.types.UIFeedback;
import main.processing.Utils;
import main.processing.reports.visitors.ticketvisitors.TicketVisitor;

/**
 * Defines the CustomerImpact Visitor that is able to compute the customer impact score of buys,
 * feature requests and UI feedbacks.
 * Used to implement the VISITOR design pattern.
 */
public class CustomerImpactVisitor implements TicketVisitor {
    /**
     * Visits a bug.
     * @param bug the visited bug.
     * @return the final impact score.
     */
    @Override
    public double visitBug(final Bug bug) {
        int frequency           = bug.getFrequency().getValue();
        int businessPriority    = bug.getBusinessPriority().getValue();
        int severityFactor      = bug.getSeverity().getValue();

        final double maxScore = 48.0;
        double impact = frequency * businessPriority * severityFactor;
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
        int businessValue   = featureRequest.getBusinessValue().getValue();
        int customerDemand  = featureRequest.getCustomerDemand().getValue();

        final double maxScore = 100.0;
        double impact = businessValue * customerDemand;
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
        int businessValue = uiFeedback.getBusinessValue().getValue();
        int usabilityScore = uiFeedback.getUsabilityScore();

        final double maxScore = 100.0;
        double impact = businessValue * usabilityScore;
        double finalImpact = Utils.calculateFinalImpact(impact, maxScore);

        return Utils.round(finalImpact);
    }
}
