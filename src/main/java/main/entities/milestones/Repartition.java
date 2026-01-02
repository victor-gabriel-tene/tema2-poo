package main.entities.milestones;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
public class Repartition {
    private final String developer;
    private final List<Integer> assignedTickets;

    public Repartition(String developer,  List<Integer> assignedTickets) {
        this.developer = developer;
        this.assignedTickets = assignedTickets;
    }
}
