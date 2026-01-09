package main.processing.reports.visitors;

import main.entities.tickets.types.Bug;
import main.entities.tickets.types.FeatureRequest;
import main.entities.tickets.types.UIFeedback;

public interface Visitor {
    double visitBug(Bug bug);
    double visitFeatureRequest(FeatureRequest featureRequest);
    double visitUIFeedback(UIFeedback uiFeedback);
}
