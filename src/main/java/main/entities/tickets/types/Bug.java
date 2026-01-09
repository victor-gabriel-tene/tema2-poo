package main.entities.tickets.types;

import lombok.Getter;
import lombok.Setter;
import main.entities.tickets.Ticket;
import main.enums.Frequency;
import main.enums.Severity;
import main.processing.reports.visitors.Element;
import main.processing.reports.visitors.Visitor;

@Getter
@Setter
public class Bug extends Ticket implements Element {
    private String expectedBehavior;
    private String actualBehavior;
    private Frequency frequency;
    private Severity severity;
    private String environment;
    private Integer errorCode;

    @Override
    public double accept(Visitor visitor) {
        return visitor.visitBug(this);
    }
}
