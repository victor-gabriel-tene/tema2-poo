package main.processing.commands.concrete;

import fileio.CommandInput;
import main.entities.Workflow;
import main.entities.comments.Comment;
import main.entities.tickets.Ticket;
import main.enums.Role;
import main.processing.commands.Command;
import main.processing.exceptions.AnonymousTicketCommentException;
import main.processing.exceptions.BaseException;

import java.util.List;

/**
 * Designs the undoAddComment command.
 * Used to implement the COMMAND design pattern.
 */
public class UndoAddCommentCommand extends Command {
    public UndoAddCommentCommand(final CommandInput commandInput, final Workflow workflow) {
        super(commandInput, workflow, List.of(Role.REPORTER, Role.DEVELOPER));
    }

    /**
     * Executes the undoAddComment command.
     * @throws BaseException exception thrown by the current command.
     */
    @Override
    public void execute() throws BaseException {
        CommandInput commandInput = getCommandInput();
        Workflow workflow = getWorkflow();

        Ticket ticket = workflow.getTickets().stream()
                .filter(t -> t.getId().equals(commandInput.getTicketID()))
                .findFirst().orElse(null);
        if (ticket == null) {
            return;
        }

        if (ticket.getReportedBy().isEmpty()) {
            throw new AnonymousTicketCommentException(
                    "Comments are not allowed on anonymous tickets."
            );
        }

        if (ticket.getComments() == null) {
            return;
        }

        List<Comment> comments = ticket.getComments().stream()
                .filter(comment -> comment.getAuthor().equals(commandInput.getUsername()))
                .toList();
        if (comments.isEmpty()) {
            return;
        }

        ticket.getComments().remove(comments.getLast());
    }
}
