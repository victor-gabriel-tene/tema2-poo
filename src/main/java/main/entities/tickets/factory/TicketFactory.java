package main.entities.tickets.factory;

import fileio.CommandInput;
import lombok.Getter;
import lombok.Setter;
import main.entities.Workflow;
import main.entities.tickets.Ticket;

/**
 * Defines the ticket factory.
 * Used to implement the FACTORY design pattern.
 * @param <T> the ticket factory type.
 */
@Setter
@Getter
public abstract class TicketFactory<T extends Ticket> {
    private final CommandInput commandInput;
    private final Workflow workflow;

    public TicketFactory(final CommandInput commandInput, final Workflow workflow) {
        this.commandInput = commandInput;
        this.workflow = workflow;
    }

    /**
     * Creates a ticket considering the factory type.
     * @return the created ticket.
     */
    public abstract T createTicket();
}
