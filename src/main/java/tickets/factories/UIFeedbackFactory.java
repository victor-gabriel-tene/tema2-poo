package tickets.factories;

import tickets.Ticket;
import tickets.TicketFactory;
import tickets.types.UIFeedback;

public class UIFeedbackFactory extends TicketFactory {
    @Override
    public Ticket createTicket() {
        return new UIFeedback();
    }
}
