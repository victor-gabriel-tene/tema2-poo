package fileio;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

/**
 * Represents the data model for command inputs.
 */
@Data
@NoArgsConstructor
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public class CommandInput {
    private String command;
    private String username;
    private LocalDate timestamp;
    private ParamInput params;
    private String name;
    private LocalDate dueDate;
    private List<String> blockingFor;
    private List<Integer> tickets;
    private List<String> assignedDevs;
    private Integer ticketID;
    private String comment;
    private FilterInput filters;
}
