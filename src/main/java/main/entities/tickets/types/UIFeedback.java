package main.entities.tickets.types;

import lombok.Setter;
import main.entities.tickets.Ticket;
import main.enums.Impact;

@Setter
public class UIFeedback extends Ticket {
    private String uiElementId;
    private Impact businessValue;
    private Integer usabilityScore;
    private String screenshotUrl;
    private String suggestedFix;
}
