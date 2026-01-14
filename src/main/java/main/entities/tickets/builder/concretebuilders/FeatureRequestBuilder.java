package main.entities.tickets.builder.concretebuilders;

import lombok.Getter;
import main.entities.comments.Comment;
import main.entities.tickets.Action;
import main.entities.tickets.builder.TicketBuilder;
import main.entities.tickets.types.FeatureRequest;
import main.enums.TicketType;
import main.enums.TicketStatus;
import main.enums.Priority;
import main.enums.Expertise;
import main.enums.Impact;
import main.enums.Demand;


import java.time.LocalDate;
import java.util.List;

/**
 * Defines the feature request builder.
 * Used to implement the BUILDER design pattern.
 */
@Getter
public class FeatureRequestBuilder implements TicketBuilder {
    private final FeatureRequest featureRequest = new FeatureRequest();

    /**
     * Sets the ticket id.
     * @param id the ticket id.
     */
    @Override
    public void setId(final Integer id) {
        featureRequest.setId(id);
    }

    /**
     * Sets the ticket type.
     * @param type the ticket type.
     */
    @Override
    public void setType(final TicketType type) {
        featureRequest.setType(type);
    }

    /**
     * Set the ticket title.
     * @param title the ticket title.
     */
    @Override
    public void setTitle(final String title) {
        featureRequest.setTitle(title);
    }

    /**
     * Sets the ticket business priority.
     * @param businessPriority the ticket business priority.
     */
    @Override
    public void setBusinessPriority(final Priority businessPriority) {
        featureRequest.setBusinessPriority(businessPriority);
    }

    /**
     * Sets the ticket status.
     * @param status the ticket status.
     */
    @Override
    public void setStatus(final TicketStatus status) {
        featureRequest.setStatus(status);
    }

    /**
     * Sets the ticket creation date.
     * @param createdAt the ticket creation date.
     */
    @Override
    public void setCreatedAt(final LocalDate createdAt) {
        featureRequest.setCreatedAt(createdAt);
    }

    /**
     * Sets the ticket assignation date.
     * @param assignedAt the assignation date.s
     */
    @Override
    public void setAssignedAt(final LocalDate assignedAt) {
        featureRequest.setAssignedAt(assignedAt);
    }

    /**
     * Sets the ticket resolution date.
     * @param solvedAt the ticket resolution date.
     */
    @Override
    public void setSolvedAt(final LocalDate solvedAt) {
        featureRequest.setSolvedAt(solvedAt);
    }

    /**
     * Sets the ticket developer.
     * @param assignedTo the ticket developer.
     */
    @Override
    public void setAssignedTo(final String assignedTo) {
        featureRequest.setAssignedTo(assignedTo);
    }

    /**
     * Sets the ticket reporter.
     * @param reportedBy the ticket reporter.
     */
    @Override
    public void setReportedBy(final String reportedBy) {
        featureRequest.setReportedBy(reportedBy);
    }

    /**
     * Set the ticket comments.
     * @param comments the ticket comments.
     */
    @Override
    public void setComments(final List<Comment> comments) {
        featureRequest.setComments(comments);
    }

    /**
     * Sets the ticket expertise area.
     * @param expertiseArea the ticket expertise area.
     */
    @Override
    public void setExpertiseArea(final Expertise expertiseArea) {
        featureRequest.setExpertiseArea(expertiseArea);
    }

    /**
     * Sets the ticket description.
     * @param description the ticket description.
     */
    @Override
    public void setDescription(final String description) {
        featureRequest.setDescription(description);
    }

    /**
     * Sets the ticket history.
     * @param actions the ticket history.
     */
    @Override
    public void setActions(final List<Action> actions) {
        featureRequest.setActions(actions);
    }

    /**
     * Sets the feature request business value.
     * @param businessValue the feature request business value.
     */
    public void setBusinessValue(final Impact businessValue) {
        featureRequest.setBusinessValue(businessValue);
    }

    /**
     * Sets the feature request customer demand.
     * @param customerDemand the feature request customer demand.
     */
    public void setCustomerDemand(final Demand customerDemand) {
        featureRequest.setCustomerDemand(customerDemand);
    }
}
