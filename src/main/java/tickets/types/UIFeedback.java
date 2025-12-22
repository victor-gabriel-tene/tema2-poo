package tickets.types;

import lombok.Setter;
import tickets.Ticket;
import enums.Impact;

@Setter
public class UIFeedback extends Ticket {
    private String uiElementId;
    private Impact businessValue;
    private int usabilityScore;
    private String screenshotUrl;
    private String suggestedFix;
}
