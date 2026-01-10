package main.processing.reports.visitors.ticketvisitors;

import main.entities.tickets.types.Bug;
import main.entities.tickets.types.FeatureRequest;
import main.entities.tickets.types.UIFeedback;

public interface TicketVisitor {
    double visitBug(Bug bug);
    double visitFeatureRequest(FeatureRequest featureRequest);
    double visitUIFeedback(UIFeedback uiFeedback);
}
