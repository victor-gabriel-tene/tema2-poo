package main.entities.tickets.factory.concretefactories;

import fileio.CommandInput;
import main.entities.Workflow;
import main.entities.tickets.builder.TicketDirector;
import main.entities.tickets.builder.concretebuilders.BugBuilder;
import main.entities.tickets.factory.TicketFactory;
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
