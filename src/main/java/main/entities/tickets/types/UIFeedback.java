package main.entities.tickets.types;

import lombok.Getter;
import lombok.Setter;
import main.entities.tickets.Ticket;
import main.enums.Impact;
import main.processing.reports.visitors.Element;
import main.processing.reports.visitors.Visitor;

@Getter
@Setter
public class UIFeedback extends Ticket implements Element {
    private String uiElementId;
    private Impact businessValue;
    private Integer usabilityScore;
    private String screenshotUrl;
    private String suggestedFix;

    @Override
    public double accept(Visitor visitor) {
        return visitor.visitUIFeedback(this);
    }
}
