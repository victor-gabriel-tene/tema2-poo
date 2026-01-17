package main.entities.tickets;

import lombok.Getter;
import lombok.Setter;
import main.entities.comments.Comment;
import main.enums.Expertise;
import main.enums.Priority;
import main.enums.TicketStatus;
import main.enums.TicketType;

import java.time.LocalDate;
import java.util.List;

@Setter
@Getter
public class Ticket {
    private Integer id;
    private TicketType type;
    private String title;
    private Priority businessPriority;
    private TicketStatus status;
    private LocalDate createdAt;
    private LocalDate assignedAt;
    private LocalDate solvedAt;
    private String assignedTo;
    private String reportedBy;
    private List<Comment> comments;
    private Expertise expertiseArea;
    private String description;
    private List<Action> actions;
}
