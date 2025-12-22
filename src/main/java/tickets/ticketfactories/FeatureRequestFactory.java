package tickets.ticketfactories;

import tickets.Ticket;
import tickets.TicketFactory;
import tickets.tickettypes.FeatureRequest;

public class FeatureRequestFactory extends TicketFactory {
    @Override
    public Ticket createTicket() {
        return new FeatureRequest();
    }
}
