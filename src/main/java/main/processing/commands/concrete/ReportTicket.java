package main.processing.commands.concrete;

import fileio.CommandInput;
import main.processing.commands.Command;

public class ReportTicket implements Command {
    CommandInput commandInput;

    public ReportTicket(CommandInput commandInput) {
        this.commandInput = commandInput;
    }

    @Override
    public void execute() {

    }
}
