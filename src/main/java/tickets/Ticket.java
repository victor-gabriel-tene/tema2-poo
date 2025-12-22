package tickets;

import lombok.Getter;
import lombok.Setter;
import enums.Expertise;
import enums.Priority;
import enums.Status;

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
