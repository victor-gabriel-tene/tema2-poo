package tickets.types;

import lombok.Setter;
import tickets.Ticket;
import tickets.enums.Frequency;
import tickets.enums.Severity;

@Setter
public class Bug extends Ticket {
    private String expectedBehavior;
    private String actualBehavior;
    private Frequency frequency;
    private Severity severity;
    private String environment;
    private int errorCode;
}
