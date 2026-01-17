package main.processing.commands;

import lombok.Getter;
import lombok.Setter;

/**
 * Defines a context that has a command which can be executed.
 * Used to implement the COMMAND design pattern.
 */
@Setter
@Getter
public class CommandInvoker {
    private Command command;

    /**
     * Executes the current command.
     */
    public void executeCommand() {
        if (command == null) {
            return;
        }

        command.execute();
    }
}
