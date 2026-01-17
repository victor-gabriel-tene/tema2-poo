package fileio;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import lombok.Data;
import lombok.NoArgsConstructor;
import main.enums.TicketType;
import main.enums.Priority;
import main.enums.Expertise;
import main.enums.Frequency;
import main.enums.Severity;
import main.enums.Impact;
import main.enums.Demand;

/**
 * Represents the data model for parameter inputs of the reportTicket command.
 */
@Data
@NoArgsConstructor
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public class ParamInput {
    private TicketType type;
    private String title;
    private Priority businessPriority;
    private String reportedBy;
    private Expertise expertiseArea;
    private String description;
    private String expectedBehavior;
    private String actualBehavior;
    private Frequency frequency;
    private Severity severity;
    private String environment;
    private Integer errorCode;
    private Impact businessValue;
    private Demand customerDemand;
    private String uiElementId;
    private Integer usabilityScore;
    private String screenshotUrl;
    private String suggestedFix;
}
