package main.entities.tickets.factories;

import main.entities.tickets.TicketFactory;
import main.entities.tickets.types.Bug;

public class BugFactory extends TicketFactory<Bug> {
    @Override
    public Bug createTicket() {
        return new Bug();
    }
}
