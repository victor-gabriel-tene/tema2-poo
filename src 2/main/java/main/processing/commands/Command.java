package main.processing.commands;

import fileio.CommandInput;
import lombok.Getter;
import lombok.Setter;
import main.entities.Workflow;
import main.enums.Role;
import main.processing.exceptions.BaseException;

import java.util.List;

/**
 * Defines a command template used by each concrete command.
 * Used to implement the COMMAND design pattern.
 */
@Setter
@Getter
public abstract class Command {
    private final CommandInput commandInput;
    private final Workflow workflow;
    private final List<Role> allowedRoles;

    public Command(final CommandInput commandInput, final Workflow workflow,
                   final List<Role> allowedRoles) {
        this.commandInput = commandInput;
        this.workflow = workflow;
        this.allowedRoles = allowedRoles;
    }

    /**
     * Executes the current command.
     * @throws BaseException exception thrown by the current command.
     */
    public abstract void execute() throws BaseException;
}
