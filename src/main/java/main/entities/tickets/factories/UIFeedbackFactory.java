package main.entities.tickets.factories;

import fileio.CommandInput;
import main.entities.Workflow;
import main.entities.tickets.TicketDirector;
import main.entities.tickets.TicketFactory;
import main.entities.tickets.builders.UIFeedbackBuilder;
import main.entities.tickets.types.UIFeedback;

public class UIFeedbackFactory extends TicketFactory<UIFeedback> {
    public UIFeedbackFactory(CommandInput commandInput, Workflow workflow) {
        super.setCommandInput(commandInput);
        super.setWorkflow(workflow);
    }

    @Override
    public UIFeedback createTicket() {
        TicketDirector director = new TicketDirector(super.getCommandInput(), super.getWorkflow());
        UIFeedbackBuilder builder = new UIFeedbackBuilder();
        director.makeUIFeedback(builder);
        return builder.getFeedback();
    }
}
