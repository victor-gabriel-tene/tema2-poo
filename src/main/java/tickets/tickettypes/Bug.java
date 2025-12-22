package tickets.tickettypes;

import tickets.Ticket;

public class Bug extends Ticket {
    public enum Frequency {
        RARE,
        OCCASIONAL,
        FREQUENT,
        ALWAYS
    }

    public enum Severity {
        MINOR,
        MODERATE,
        SEVERE
    }

    private String expectedBehavior;
    private String actualBehavior;
    private Frequency frequency;
    private Severity severity;
    private String environment;
    private int errorCode;
}
