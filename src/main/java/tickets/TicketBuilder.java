package tickets;

import tickets.enums.Expertise;
import tickets.enums.Priority;
import tickets.enums.Status;

public interface TicketBuilder {
    void setId(int id);
    void setType(String type);
    void setBusinessPriority(Priority businessPriority);
    void setStatus(Status status);
    void setExpertiseArea(Expertise expertiseArea);
    void setDescription(String description);
    void setReportedBy(String reportedBy);
}
