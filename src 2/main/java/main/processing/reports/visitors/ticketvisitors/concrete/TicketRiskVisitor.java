package main.processing.reports.visitors.ticketvisitors.concrete;

import main.entities.tickets.types.Bug;
import main.entities.tickets.types.FeatureRequest;
import main.entities.tickets.types.UIFeedback;
import main.processing.Utils;
import main.processing.reports.visitors.ticketvisitors.TicketVisitor;

/**
 * Defines the TicketRisk Visitor that is able to calculate the ticket risk of buys,
 * feature requests and UI feedbacks.
 * Used to implement the VISITOR design pattern.
 */
public class TicketRiskVisitor implements TicketVisitor {
    /**
     * Visits a bug.
     * @param bug the visited bug.
     * @return the final impact score.
     */
    @Override
    public double visitBug(final Bug bug) {
        int frequency       = bug.getFrequency().getValue();
        int severityFactor  = bug.getSeverity().getValue();

        final double maxScore = 12.0;
        double impact = frequency * severityFactor;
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

        final double maxScore = 20.0;
        double impact = businessValue + customerDemand;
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

        final double maxScore = 100.0;
        final double value = 11;
        double impact = (value - usabilityScore) * businessValue;
        double finalImpact = Utils.calculateFinalImpact(impact, maxScore);

        return Utils.round(finalImpact);
    }
}
