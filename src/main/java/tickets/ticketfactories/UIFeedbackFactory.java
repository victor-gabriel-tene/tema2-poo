package tickets.ticketfactories;

import tickets.Ticket;
import tickets.TicketFactory;
import tickets.tickettypes.UIFeedback;

public class UIFeedbackFactory extends TicketFactory {
    @Override
    public Ticket createTicket() {
        return new UIFeedback();
    }
}
