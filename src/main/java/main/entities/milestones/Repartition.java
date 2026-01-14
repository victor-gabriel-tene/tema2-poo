package main.entities.milestones;

import lombok.Getter;

import java.util.List;

/**
 * Defines a developer repartition.
 */
@Getter
public class Repartition {
    private final String developer;
    private final List<Integer> assignedTickets;

    public Repartition(final String developer, final List<Integer> assignedTickets) {
        this.developer = developer;
        this.assignedTickets = assignedTickets;
    }
}
