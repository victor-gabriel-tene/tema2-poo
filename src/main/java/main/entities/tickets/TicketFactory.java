package main.entities.tickets;

import fileio.CommandInput;
import lombok.Getter;
import lombok.Setter;
import main.entities.Workflow;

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
