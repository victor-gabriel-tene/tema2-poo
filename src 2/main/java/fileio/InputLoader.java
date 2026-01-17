package fileio;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import lombok.Getter;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Deserializes the JSON file into arrays of the UserInput and CommandInput data models.
 */
@Getter
public final class InputLoader {
    private final ArrayList<UserInput> users;
    private final ArrayList<CommandInput> commands;

    public InputLoader(final String usersPath, final String commandsPath) throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
        mapper.enable(DeserializationFeature.READ_UNKNOWN_ENUM_VALUES_AS_NULL);

        List<UserInput> userInputs = mapper.readValue(new File(usersPath),
                new TypeReference<List<UserInput>>() { });
        List<CommandInput> commandInputs = mapper.readValue(new File(commandsPath),
                new TypeReference<List<CommandInput>>() { });

        this.users = new ArrayList<>(userInputs);
        this.commands = new ArrayList<>(commandInputs);
    }
}
