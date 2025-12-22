package tickets.ticketfactories;

import tickets.Ticket;
import tickets.TicketFactory;
import tickets.tickettypes.Bug;

public class BugFactory extends TicketFactory {
    @Override
    public Ticket createTicket() {
        return new Bug();
    }
}
