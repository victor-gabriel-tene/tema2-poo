package main.entities.tickets.factories;

import fileio.CommandInput;
import main.entities.Workflow;
import main.entities.tickets.TicketDirector;
import main.entities.tickets.TicketFactory;
import main.entities.tickets.builders.BugBuilder;
import main.entities.tickets.types.Bug;

public class BugFactory extends TicketFactory<Bug> {
    public BugFactory(CommandInput commandInput, Workflow workflow) {
        super(commandInput, workflow);
    }

    @Override
    public Bug createTicket() {
        TicketDirector director = new TicketDirector(super.getCommandInput(), super.getWorkflow());
        BugBuilder builder = new BugBuilder();
        director.makeBug(builder);
        return builder.getBug();
    }
}
