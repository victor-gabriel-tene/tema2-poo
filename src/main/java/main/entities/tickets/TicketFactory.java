package main.entities.tickets;

public abstract class TicketFactory<T extends Ticket> {
    public abstract T createTicket();
}
