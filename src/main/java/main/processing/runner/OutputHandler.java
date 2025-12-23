package main.processing.runner;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import fileio.CommandInput;

import java.util.List;

public class OutputHandler {
    private final CommandInput commandInput;
    private final List<ObjectNode> outputs;
    private static final ObjectMapper MAPPER = new ObjectMapper();

    public OutputHandler(CommandInput commandInput, List<ObjectNode> outputs) {
        this.commandInput = commandInput;
        this.outputs = outputs;
    }

    public void errorOutput(String errorMessage) {
        ObjectNode node = MAPPER.createObjectNode();
        node.put("command", commandInput.getCommand());
        node.put("username", commandInput.getUsername());
        node.put("timestamp", commandInput.getTimestamp());
        node.put("error", errorMessage);
        outputs.add(node);
    }
}
