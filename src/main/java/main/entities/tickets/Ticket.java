package main.entities.tickets;

import lombok.Getter;
import lombok.Setter;
import main.enums.Expertise;
import main.enums.Priority;
import main.enums.Status;

@Setter
@Getter
public class Ticket {
    private int id;
    private String type;
    private String title;
    private Priority businessPriority;
    private Status status = Status.OPEN;
    private Expertise expertiseArea;
    private String description;
    private String reportedBy;
}
