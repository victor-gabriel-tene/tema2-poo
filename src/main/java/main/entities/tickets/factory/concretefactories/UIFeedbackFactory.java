package main.entities.tickets.factory.concretefactories;

import fileio.CommandInput;
import main.entities.Workflow;
import main.entities.tickets.builder.TicketDirector;
import main.entities.tickets.builder.concretebuilders.UIFeedbackBuilder;
import main.entities.tickets.factory.TicketFactory;
import main.entities.tickets.types.UIFeedback;

/**
 * Defines the UI feedback factory.
 * Used to implement the FACTORY design pattern.
 */
public class UIFeedbackFactory extends TicketFactory<UIFeedback> {
    public UIFeedbackFactory(final CommandInput commandInput, final Workflow workflow) {
        super(commandInput, workflow);
    }

    /**
     * Creates a UI feedback.
     * @return the created UI feedback.
     */
    @Override
    public UIFeedback createTicket() {
        TicketDirector director = new TicketDirector(super.getCommandInput(), super.getWorkflow());
        UIFeedbackBuilder builder = new UIFeedbackBuilder();
        director.makeUIFeedback(builder);
        return builder.getFeedback();
    }
}
