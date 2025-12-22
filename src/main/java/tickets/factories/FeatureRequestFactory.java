package tickets.factories;

import tickets.TicketFactory;
import tickets.types.FeatureRequest;

public class FeatureRequestFactory extends TicketFactory<FeatureRequest> {
    @Override
    public FeatureRequest createTicket() {
        return new FeatureRequest();
    }
}
