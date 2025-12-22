package tickets.factories;

import tickets.Ticket;
import tickets.TicketFactory;
import tickets.types.Bug;

public class BugFactory extends TicketFactory {
    @Override
    public Ticket createTicket() {
        return new Bug();
    }
}
