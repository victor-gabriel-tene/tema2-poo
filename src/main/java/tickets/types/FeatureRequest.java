package tickets.types;

import lombok.Setter;
import tickets.Ticket;
import enums.Demand;
import enums.Impact;

@Setter
public class FeatureRequest extends Ticket {
    private Impact businessValue;
    private Demand customerDemand;
}
