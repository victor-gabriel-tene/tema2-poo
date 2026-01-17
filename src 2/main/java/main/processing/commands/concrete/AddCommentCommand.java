package main.processing.commands.concrete;

import fileio.CommandInput;
import main.entities.Workflow;
import main.entities.comments.Comment;
import main.entities.tickets.Ticket;
import main.entities.users.User;
import main.enums.Role;
import main.enums.TicketStatus;
import main.processing.commands.Command;
import main.processing.exceptions.AnonymousTicketCommentException;
import main.processing.exceptions.BaseException;
import main.processing.exceptions.ClosedTicketCommentException;
import main.processing.exceptions.CommentLengthException;
import main.processing.exceptions.UnreportedTicketCommentException;
import main.processing.exceptions.UnassignedTicketException;

import java.util.List;

/**
 * Designs the addComment command.
 * Used to implement the COMMAND design pattern.
 */
public class AddCommentCommand extends Command {
    public AddCommentCommand(final CommandInput commandInput, final Workflow workflow) {
        super(commandInput, workflow, List.of(Role.REPORTER, Role.DEVELOPER));
    }

    /**
     * Executes the addComment command.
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

        User user = workflow.findUser(commandInput.getUsername());
        if (user == null) {
            return;
        }

        if (user.getRole().equals(Role.REPORTER)
                && ticket.getStatus().equals(TicketStatus.CLOSED)) {
            throw new ClosedTicketCommentException(
                    "Reporters cannot comment on CLOSED tickets."
            );
        }

        Comment comment = new Comment(commandInput.getUsername(),
                commandInput.getComment(), commandInput.getTimestamp());

        final int minCommentLength = 10;
        if (comment.getContent().length() < minCommentLength) {
            throw new CommentLengthException(
                    "Comment must be at least 10 characters long."
            );
        }

        if (user.getRole().equals(Role.DEVELOPER)
                && !user.getUsername().equals(ticket.getAssignedTo())) {
            throw new UnassignedTicketException(
                    "Ticket " + ticket.getId()
                            + " is not assigned to the developer " + user.getUsername() + "."
            );
        }

        if (user.getRole().equals(Role.REPORTER)
                && !user.getUsername().equals(ticket.getReportedBy())) {
            throw new UnreportedTicketCommentException(
                    "Reporter " + user.getUsername()
                            + " cannot comment on ticket " + ticket.getId() + "."
            );
        }

        ticket.getComments().add(comment);
    }
}
