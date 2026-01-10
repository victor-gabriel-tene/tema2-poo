package main.entities.tickets.types;

import lombok.Getter;
import lombok.Setter;
import main.entities.tickets.Ticket;
import main.enums.Impact;
import main.processing.reports.visitors.ticketvisitors.TicketElement;
import main.processing.reports.visitors.ticketvisitors.TicketVisitor;

@Getter
@Setter
public class UIFeedback extends Ticket implements TicketElement {
    private String uiElementId;
    private Impact businessValue;
    private Integer usabilityScore;
    private String screenshotUrl;
    private String suggestedFix;

    @Override
    public double accept(TicketVisitor visitor) {
        return visitor.visitUIFeedback(this);
    }
}
