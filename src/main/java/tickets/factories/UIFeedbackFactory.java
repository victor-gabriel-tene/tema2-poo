package tickets.factories;

import tickets.TicketFactory;
import tickets.types.UIFeedback;

public class UIFeedbackFactory extends TicketFactory<UIFeedback> {
    @Override
    public UIFeedback createTicket() {
        return new UIFeedback();
    }
}
