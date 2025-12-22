package tickets;

import enums.Expertise;
import enums.Priority;
import enums.Status;

public interface TicketBuilder {
    void setId(int id);
    void setType(String type);
    void setBusinessPriority(Priority businessPriority);
    void setStatus(Status status);
    void setExpertiseArea(Expertise expertiseArea);
    void setDescription(String description);
    void setReportedBy(String reportedBy);
}
