package main.processing.reports.visitors.ticketvisitors;

import main.entities.tickets.types.Bug;
import main.entities.tickets.types.FeatureRequest;
import main.entities.tickets.types.UIFeedback;

/**
 * Defines the TicketVisitor that should be able to visit bugs, feature requests and UI feedbacks.
 * Used to implement the VISITOR design pattern.
 */
public interface TicketVisitor {
    /**
     * Visits a bug.
     * @param bug the visited bug.
     * @return the final impact score.
     */
    double visitBug(Bug bug);

    /**
     * Visits a feature request.
     * @param featureRequest the visited feature request.
     * @return the final impact score.
     */
    double visitFeatureRequest(FeatureRequest featureRequest);

    /**
     * Visits an UI feedback.
     * @param uiFeedback the visited UI feedback.
     * @return the final impact score.
     */
    double visitUIFeedback(UIFeedback uiFeedback);
}
