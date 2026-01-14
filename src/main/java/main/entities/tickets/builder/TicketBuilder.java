package main.entities.tickets.builder;

import main.entities.comments.Comment;
import main.entities.tickets.Action;
import main.enums.Expertise;
import main.enums.Priority;
import main.enums.TicketStatus;
import main.enums.TicketType;

import java.time.LocalDate;
import java.util.List;

/**
 * Defines the ticket builder that is able to set each field of a ticket.
 * Used to implement the BUILDER design pattern.
 */
public interface TicketBuilder {
    /**
     * Sets the ticket id.
     * @param id the ticket id.
     */
    void setId(Integer id);

    /**
     * Sets the ticket type.
     * @param type the ticket type.
     */
    void setType(TicketType type);

    /**
     * Set the ticket title.
     * @param title the ticket title.
     */
    void setTitle(String title);

    /**
     * Sets the ticket business priority.
     * @param businessPriority the ticket business priority.
     */
    void setBusinessPriority(Priority businessPriority);

    /**
     * Sets the ticket status.
     * @param status the ticket status.
     */
    void setStatus(TicketStatus status);

    /**
     * Sets the ticket creation date.
     * @param createdAt the ticket creation date.
     */
    void setCreatedAt(LocalDate createdAt);

    /**
     * Sets the ticket assignation date.
     * @param assignedAt the assignation date.s
     */
    void setAssignedAt(LocalDate assignedAt);

    /**
     * Sets the ticket resolution date.
     * @param solvedAt the ticket resolution date.
     */
    void setSolvedAt(LocalDate solvedAt);

    /**
     * Sets the ticket developer.
     * @param assignedTo the ticket developer.
     */
    void setAssignedTo(String assignedTo);

    /**
     * Sets the ticket reporter.
     * @param reportedBy the ticket reporter.
     */
    void setReportedBy(String reportedBy);

    /**
     * Set the ticket comments.
     * @param comments the ticket comments.
     */
    void setComments(List<Comment> comments);

    /**
     * Sets the ticket expertise area.
     * @param expertiseArea the ticket expertise area.
     */
    void setExpertiseArea(Expertise expertiseArea);

    /**
     * Sets the ticket description.
     * @param description the ticket description.
     */
    void setDescription(String description);

    /**
     * Sets the ticket history.
     * @param actions the ticket history.
     */
    void setActions(List<Action> actions);
}
