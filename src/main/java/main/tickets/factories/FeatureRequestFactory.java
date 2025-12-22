package main.tickets.factories;

import main.tickets.TicketFactory;
import main.tickets.types.FeatureRequest;

public class FeatureRequestFactory extends TicketFactory<FeatureRequest> {
    @Override
    public FeatureRequest createTicket() {
        return new FeatureRequest();
    }
}
