package main.entities.tickets.factories;

import main.entities.tickets.TicketFactory;
import main.entities.tickets.types.UIFeedback;

public class UIFeedbackFactory extends TicketFactory<UIFeedback> {
    @Override
    public UIFeedback createTicket() {
        return new UIFeedback();
    }
}
