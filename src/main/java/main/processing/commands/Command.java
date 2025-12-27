package main.processing.commands;

import fileio.CommandInput;
import lombok.Getter;
import lombok.Setter;
import main.entities.Workflow;
import main.enums.Role;
import main.processing.exceptions.BaseException;

import java.util.List;

@Setter
@Getter
public abstract class Command {
    private CommandInput commandInput;
    private Workflow workflow;
    private List<Role> allowedRoles;

    public Command(CommandInput commandInput, Workflow workflow, List<Role> allowedRoles) {
        this.commandInput = commandInput;
        this.workflow = workflow;
        this.allowedRoles = allowedRoles;
    }

    public abstract void execute() throws BaseException;
}
