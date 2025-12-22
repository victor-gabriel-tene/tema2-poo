package tickets.tickettypes;

import tickets.Ticket;

public class UIFeedback extends Ticket {
    private String uiElementId;
    private Impact businessValue;
    private int usabilityScore;
    private String screenshotUrl;
    private String suggestedFix;
}
