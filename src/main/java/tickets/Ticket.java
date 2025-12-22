package tickets;

import lombok.Getter;
import lombok.Setter;
import tickets.enums.Expertise;
import tickets.enums.Priority;
import tickets.enums.Status;

@Setter
@Getter
public class Ticket {
    private int id;
    private String type;
    private String title;
    private Priority businessPriority;
    private Status status;
    private Expertise expertiseArea;
    private String description;
    private String reportedBy;
}
