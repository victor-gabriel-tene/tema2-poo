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

@Getter
public final class InputLoader {
    private final ArrayList<UserInput> users;
    private final ArrayList<CommandInput> commands;

    public InputLoader(final String usersPath, final String commandsPath) throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
        mapper.enable(DeserializationFeature.READ_UNKNOWN_ENUM_VALUES_AS_NULL);

        List<UserInput> users = mapper.readValue(new File(usersPath),
                new TypeReference<List<UserInput>>() {});
        List<CommandInput> commands = mapper.readValue(new File(commandsPath),
                new TypeReference<List<CommandInput>>() {});

        this.users = new ArrayList<>(users);
        this.commands = new ArrayList<>(commands);
    }
}
