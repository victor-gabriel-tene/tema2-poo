package tickets.factories;

import tickets.TicketFactory;
import tickets.types.Bug;

public class BugFactory extends TicketFactory<Bug> {
    @Override
    public Bug createTicket() {
        return new Bug();
    }
}
