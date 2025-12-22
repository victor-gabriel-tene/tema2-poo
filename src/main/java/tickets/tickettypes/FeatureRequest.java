package tickets.tickettypes;

import tickets.Ticket;

public class FeatureRequest extends Ticket {
    public enum Demand {
        LOW,
        MEDIUM,
        HIGH,
        VERY_HIGH
    }

    private Impact businessValue;
    private Demand customerDemand;
}
