package main.entities.tickets.types;

import lombok.Getter;
import lombok.Setter;
import main.entities.tickets.Ticket;
import main.enums.Demand;
import main.enums.Impact;
import main.processing.reports.visitors.ticketvisitors.TicketElement;
import main.processing.reports.visitors.ticketvisitors.TicketVisitor;

@Getter
@Setter
public class FeatureRequest extends Ticket implements TicketElement {
    private Impact businessValue;
    private Demand customerDemand;

    @Override
    public double accept(TicketVisitor visitor) {
        return visitor.visitFeatureRequest(this);
    }
}
