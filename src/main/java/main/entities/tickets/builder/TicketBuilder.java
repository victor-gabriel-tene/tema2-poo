package main.entities.tickets.builder;

import main.entities.comments.Comment;
import main.entities.tickets.Action;
import main.enums.Expertise;
import main.enums.Priority;
import main.enums.TicketStatus;
import main.enums.TicketType;

import java.time.LocalDate;
import java.util.List;

public interface TicketBuilder {
    void setId(Integer id);
    void setType(TicketType type);
    void setTitle(String title);
    void setBusinessPriority(Priority businessPriority);
    void setStatus(TicketStatus status);
    void setCreatedAt(LocalDate createdAt);
    void setAssignedAt(LocalDate assignedAt);
    void setSolvedAt(LocalDate solvedAt);
    void setAssignedTo(String assignedTo);
    void setReportedBy(String reportedBy);
    void setComments(List<Comment> comments);
    void setExpertiseArea(Expertise expertiseArea);
    void setDescription(String description);
    void setActions(List<Action> actions);
}
