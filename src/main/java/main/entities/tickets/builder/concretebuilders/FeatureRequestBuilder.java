package main.entities.tickets.builder.concretebuilders;

import lombok.Getter;
import main.entities.comments.Comment;
import main.entities.tickets.Action;
import main.entities.tickets.builder.TicketBuilder;
import main.enums.*;
import main.entities.tickets.types.FeatureRequest;

import java.time.LocalDate;
import java.util.List;

@Getter
public class FeatureRequestBuilder implements TicketBuilder {
    private final FeatureRequest featureRequest = new FeatureRequest();

    @Override
    public void setId(Integer id) {
        featureRequest.setId(id);
    }

    @Override
    public void setType(TicketType type) {
        featureRequest.setType(type);
    }

    @Override
    public void setTitle(String title) {
        featureRequest.setTitle(title);
    }

    @Override
    public void setBusinessPriority(Priority businessPriority) {
        featureRequest.setBusinessPriority(businessPriority);
    }

    @Override
    public void setStatus(TicketStatus status) {
        featureRequest.setStatus(status);
    }

    @Override
    public void setCreatedAt(LocalDate createdAt) {
        featureRequest.setCreatedAt(createdAt);
    }

    @Override
    public void setAssignedAt(LocalDate assignedAt) {
        featureRequest.setAssignedAt(assignedAt);
    }

    @Override
    public void setSolvedAt(LocalDate solvedAt) {
        featureRequest.setSolvedAt(solvedAt);
    }

    @Override
    public void setAssignedTo(String assignedTo) {
        featureRequest.setAssignedTo(assignedTo);
    }

    @Override
    public void setReportedBy(String reportedBy) {
        featureRequest.setReportedBy(reportedBy);
    }

    @Override
    public void setComments(List<Comment> comments) {
        featureRequest.setComments(comments);
    }

    @Override
    public void setExpertiseArea(Expertise expertiseArea) {
        featureRequest.setExpertiseArea(expertiseArea);
    }

    @Override
    public void setDescription(String description) {
        featureRequest.setDescription(description);
    }

    @Override
    public void setActions(List<Action> actions) {
        featureRequest.setActions(actions);
    }

    public void setBusinessValue(Impact businessValue) {
        featureRequest.setBusinessValue(businessValue);
    }

    public void setCustomerDemand(Demand customerDemand) {
        featureRequest.setCustomerDemand(customerDemand);
    }
}
