package main.processing.runner;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import fileio.CommandInput;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Setter
@Getter
public class OutputHandler {
    private CommandInput commandInput;
    private final List<ObjectNode> outputs;
    private static final ObjectMapper MAPPER = new ObjectMapper();

    public OutputHandler(List<ObjectNode> outputs) {
        this.outputs = outputs;
    }

    public void errorOutput(String errorMessage) {
        ObjectNode node = MAPPER.createObjectNode();
        node.put("command", commandInput.getCommand());
        node.put("username", commandInput.getUsername());
        node.put("timestamp", String.valueOf(commandInput.getTimestamp()));
        node.put("error", errorMessage);
        outputs.add(node);
    }
}
