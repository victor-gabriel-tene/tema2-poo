package main.processing.commands.concrete;

import fileio.CommandInput;
import main.entities.Workflow;
import main.entities.comments.Comment;
import main.entities.tickets.Ticket;
import main.enums.Role;
import main.processing.commands.Command;
import main.processing.exceptions.BaseException;

import java.util.ArrayList;
import java.util.List;

public class AddCommentCommand extends Command {
    public AddCommentCommand(CommandInput commandInput, Workflow workflow) {
        List<Role> roles = List.of(Role.REPORTER, Role.DEVELOPER);
        super(commandInput, workflow, roles);
    }

    @Override
    public void execute() throws BaseException {
        CommandInput commandInput = getCommandInput();
        Workflow workflow = getWorkflow();

        // TODO: Error Handling

        Ticket ticket = workflow.getTickets().stream()
                .filter(t -> t.getId().equals(commandInput.getTicketID()))
                .findFirst().orElse(null);

        if (ticket == null) { return; }

        Comment comment = new Comment(commandInput.getUsername(),
                commandInput.getComment(), commandInput.getTimestamp());

        if (ticket.getComments() == null) {
            ticket.setComments(new ArrayList<>());
        }
        ticket.getComments().add(comment);
    }
}
