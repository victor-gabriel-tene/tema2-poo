package main.entities.tickets.types;

import lombok.Setter;
import main.entities.tickets.Ticket;
import main.enums.Frequency;
import main.enums.Severity;

@Setter
public class Bug extends Ticket {
    private String expectedBehavior;
    private String actualBehavior;
    private Frequency frequency;
    private Severity severity;
    private String environment;
    private Integer errorCode;
}
