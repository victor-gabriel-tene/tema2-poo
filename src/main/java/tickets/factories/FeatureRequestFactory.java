package tickets.factories;

import tickets.Ticket;
import tickets.TicketFactory;
import tickets.types.FeatureRequest;

public class FeatureRequestFactory extends TicketFactory {
    @Override
    public Ticket createTicket() {
        return new FeatureRequest();
    }
}
