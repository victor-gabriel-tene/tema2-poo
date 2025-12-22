package tickets.types;

import lombok.Setter;
import tickets.Ticket;
import tickets.enums.Demand;
import tickets.enums.Impact;

@Setter
public class FeatureRequest extends Ticket {
    private Impact businessValue;
    private Demand customerDemand;
}
