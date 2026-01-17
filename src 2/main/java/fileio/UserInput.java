package fileio;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import lombok.Data;
import lombok.NoArgsConstructor;
import main.enums.Expertise;
import main.enums.Role;
import main.enums.Seniority;

import java.time.LocalDate;
import java.util.List;

/**
 * Represents the data model for user inputs.
 */
@Data
@NoArgsConstructor
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public class UserInput {
    private String username;
    private Role role;
    private String email;
    private LocalDate hireDate;
    private Seniority seniority;
    private Expertise expertiseArea;
    private List<String> subordinates;
}
