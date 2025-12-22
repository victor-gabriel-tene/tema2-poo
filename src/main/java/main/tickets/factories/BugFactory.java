package main.tickets.factories;

import main.tickets.TicketFactory;
import main.tickets.types.Bug;

public class BugFactory extends TicketFactory<Bug> {
    @Override
    public Bug createTicket() {
        return new Bug();
    }
}
