package main.entities.tickets.types;

import lombok.Getter;
import lombok.Setter;
import main.entities.tickets.Ticket;
import main.enums.Impact;
import main.processing.reports.visitors.ticketvisitors.TicketElement;
import main.processing.reports.visitors.ticketvisitors.TicketVisitor;

/**
 * Defines an UI feedback.
 */
@Getter
@Setter
public class UIFeedback extends Ticket implements TicketElement {
    private String uiElementId;
    private Impact businessValue;
    private Integer usabilityScore;
    private String screenshotUrl;
    private String suggestedFix;

    /**
     * Accepts a visitor.
     * @param visitor the accepted visitor.
     * @return the final impact score.
     */
    @Override
    public double accept(final TicketVisitor visitor) {
        return visitor.visitUIFeedback(this);
    }
}
