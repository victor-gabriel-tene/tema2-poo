package main.tickets.factories;

import main.tickets.TicketFactory;
import main.tickets.types.UIFeedback;

public class UIFeedbackFactory extends TicketFactory<UIFeedback> {
    @Override
    public UIFeedback createTicket() {
        return new UIFeedback();
    }
}
