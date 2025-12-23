package main.entities.tickets.factories;

import main.entities.tickets.TicketFactory;
import main.entities.tickets.types.FeatureRequest;

public class FeatureRequestFactory extends TicketFactory<FeatureRequest> {
    @Override
    public FeatureRequest createTicket() {
        return new FeatureRequest();
    }
}
