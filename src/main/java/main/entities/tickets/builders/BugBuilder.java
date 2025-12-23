package main.entities.tickets.builders;

import lombok.Getter;
import main.enums.*;
import main.entities.tickets.TicketBuilder;
import main.entities.tickets.types.Bug;

@Getter
public class BugBuilder implements TicketBuilder {
    private final Bug bug = new Bug();

    @Override
    public void setId(int id) {
        bug.setId(id);
    }

    @Override
    public void setType(String type) {
        bug.setType(type);
    }

    @Override
    public void setBusinessPriority(Priority businessPriority) {
        bug.setBusinessPriority(businessPriority);
    }

    @Override
    public void setStatus(Status status) {
        bug.setStatus(status);
    }

    @Override
    public void setExpertiseArea(Expertise expertiseArea) {
        bug.setExpertiseArea(expertiseArea);
    }

    @Override
    public void setDescription(String description) {
        bug.setDescription(description);
    }

    @Override
    public void setReportedBy(String reportedBy) {
        bug.setReportedBy(reportedBy);
    }

    public void setExpectedBehavior(String expectedBehavior) {
        bug.setExpectedBehavior(expectedBehavior);
    }

    public void setActualBehavior(String actualBehavior) {
        bug.setActualBehavior(actualBehavior);
    }

    public void setFrequency(Frequency frequency) {
        bug.setFrequency(frequency);
    }

    public void setSeverity(Severity severity) {
        bug.setSeverity(severity);
    }

    public void setEnvironment(String environment) {
        bug.setEnvironment(environment);
    }

    public void setErrorCode(int errorCode) {
        bug.setErrorCode(errorCode);
    }
}
