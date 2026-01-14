package main.entities.tickets.types;

import lombok.Getter;
import lombok.Setter;
import main.entities.tickets.Ticket;
import main.enums.Frequency;
import main.enums.Severity;
import main.processing.reports.visitors.ticketvisitors.TicketElement;
import main.processing.reports.visitors.ticketvisitors.TicketVisitor;

/**
 * Defines a bug.
 */
@Getter
@Setter
public class Bug extends Ticket implements TicketElement {
    private String expectedBehavior;
    private String actualBehavior;
    private Frequency frequency;
    private Severity severity;
    private String environment;
    private Integer errorCode;

    /**
     * Accepts a visitor.
     * @param visitor the accepted visitor.
     * @return the final impact score.
     */
    @Override
    public double accept(final TicketVisitor visitor) {
        return visitor.visitBug(this);
    }
}
