package main.entities.tickets.builders;

import lombok.Getter;
import main.enums.*;
import main.entities.tickets.TicketBuilder;
import main.entities.tickets.types.FeatureRequest;

@Getter
public class FeatureRequestBuilder implements TicketBuilder {
    private final FeatureRequest featureRequest = new FeatureRequest();

    @Override
    public void setId(int id) {
        featureRequest.setId(id);
    }

    @Override
    public void setType(String type) {
        featureRequest.setType(type);
    }

    @Override
    public void setBusinessPriority(Priority businessPriority) {
        featureRequest.setBusinessPriority(businessPriority);
    }

    @Override
    public void setStatus(Status status) {
        featureRequest.setStatus(status);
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
    public void setReportedBy(String reportedBy) {
        featureRequest.setReportedBy(reportedBy);
    }

    public void setBusinessValue(Impact businessValue) {
        featureRequest.setBusinessValue(businessValue);
    }

    public void setCustomerDemand(Demand customerDemand) {
        featureRequest.setCustomerDemand(customerDemand);
    }
}
