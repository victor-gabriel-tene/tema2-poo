package main.entities.tickets.types;

import lombok.Getter;
import lombok.Setter;
import main.entities.tickets.Ticket;
import main.enums.Demand;
import main.enums.Impact;
import main.processing.reports.visitors.ticketvisitors.TicketElement;
import main.processing.reports.visitors.ticketvisitors.TicketVisitor;

/**
 * Defines a feature request.
 */
@Getter
@Setter
public class FeatureRequest extends Ticket implements TicketElement {
    private Impact businessValue;
    private Demand customerDemand;

    /**
     * Accepts a visitor.
     * @param visitor the accepted visitor.
     * @return the final impact score.
     */
    @Override
    public double accept(final TicketVisitor visitor) {
        return visitor.visitFeatureRequest(this);
    }
}
