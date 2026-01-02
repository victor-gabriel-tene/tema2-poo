package main.entities.tickets.factory;

import fileio.CommandInput;
import lombok.Getter;
import lombok.Setter;
import main.entities.Workflow;
import main.entities.tickets.Ticket;

@Setter
@Getter
public abstract class TicketFactory<T extends Ticket> {
    private CommandInput commandInput;
    private Workflow workflow;

    public TicketFactory(CommandInput commandInput, Workflow workflow) {
        this.commandInput = commandInput;
        this.workflow = workflow;
    }

    public abstract T createTicket();
}
