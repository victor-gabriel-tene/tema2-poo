package main.entities.tickets.factory.concretefactories;

import fileio.CommandInput;
import main.entities.Workflow;
import main.entities.tickets.builder.TicketDirector;
import main.entities.tickets.builder.concretebuilders.BugBuilder;
import main.entities.tickets.factory.TicketFactory;
import main.entities.tickets.types.Bug;

/**
 * Defines the bug factory.
 * Used to implement the FACTORY design pattern.
 */
public class BugFactory extends TicketFactory<Bug> {
    public BugFactory(final CommandInput commandInput, final Workflow workflow) {
        super(commandInput, workflow);
    }

    /**
     * Creates a bug.
     * @return the created bug.
     */
    @Override
    public Bug createTicket() {
        TicketDirector director = new TicketDirector(super.getCommandInput(), super.getWorkflow());
        BugBuilder builder = new BugBuilder();
        director.makeBug(builder);
        return builder.getBug();
    }
}
