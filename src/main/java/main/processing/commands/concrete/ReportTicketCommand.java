package main.processing.commands.concrete;

import fileio.CommandInput;
import main.enums.Role;
import main.processing.commands.Command;

import java.util.ArrayList;
import java.util.List;

public class ReportTicketCommand extends Command {
    CommandInput commandInput;

    public ReportTicketCommand(CommandInput commandInput) {
        this.commandInput = commandInput;

        List<Role> roles = new ArrayList<>();
        roles.add(Role.REPORTER);
        super.setAllowedRoles(roles);
    }

    @Override
    public void execute() {

    }
}
