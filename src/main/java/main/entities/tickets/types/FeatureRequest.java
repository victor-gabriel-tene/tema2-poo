package main.entities.tickets.types;

import lombok.Getter;
import lombok.Setter;
import main.entities.tickets.Ticket;
import main.enums.Demand;
import main.enums.Impact;
import main.processing.reports.visitors.Element;
import main.processing.reports.visitors.Visitor;

@Getter
@Setter
public class FeatureRequest extends Ticket implements Element {
    private Impact businessValue;
    private Demand customerDemand;

    @Override
    public double accept(Visitor visitor) {
        return visitor.visitFeatureRequest(this);
    }
}
