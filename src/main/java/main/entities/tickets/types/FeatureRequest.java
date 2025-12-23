package main.entities.tickets.types;

import lombok.Setter;
import main.entities.tickets.Ticket;
import main.enums.Demand;
import main.enums.Impact;

@Setter
public class FeatureRequest extends Ticket {
    private Impact businessValue;
    private Demand customerDemand;
}
