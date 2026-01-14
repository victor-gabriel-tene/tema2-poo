package fileio;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import lombok.Data;
import lombok.NoArgsConstructor;
import main.enums.Expertise;
import main.enums.SearchType;
import main.enums.Priority;
import main.enums.TicketType;
import main.enums.Seniority;

import java.time.LocalDate;
import java.util.List;

/**
 * Represents the data model for filter inputs of the search command.
 */
@Data
@NoArgsConstructor
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public class FilterInput {
    private SearchType searchType;
    private Priority businessPriority;
    private TicketType type;
    private LocalDate createdAt;
    private LocalDate createdBefore;
    private LocalDate createdAfter;
    private Boolean availableForAssignment;

    private List<String> keywords;
    private Expertise expertiseArea;
    private Seniority seniority;
    private Double performanceScoreAbove;
    private Double performanceScoreBelow;
}
