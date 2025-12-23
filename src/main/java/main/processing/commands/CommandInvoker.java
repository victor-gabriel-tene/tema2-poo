package main.processing.commands;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class CommandInvoker {
    private Command command;

    public void executeCommand() {
        if (command == null) {
            return;
        }

        command.execute();
    }
}
