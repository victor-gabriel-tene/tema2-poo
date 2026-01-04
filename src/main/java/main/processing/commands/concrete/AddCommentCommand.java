package main.processing.commands.concrete;

import fileio.CommandInput;
import main.entities.Workflow;
import main.entities.comments.Comment;
import main.entities.tickets.Ticket;
import main.entities.users.User;
import main.enums.Role;
import main.enums.TicketStatus;
import main.processing.commands.Command;
import main.processing.exceptions.*;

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

        if (ticket.getReportedBy().isEmpty()) {
            throw new AnonymousTicketCommentException(
                    "Comments are not allowed on anonymous tickets."
            );
        }

        User user = workflow.findUser(commandInput.getUsername());
        if (user == null) { return; }

        if (user.getRole().equals(Role.REPORTER) &&
                ticket.getStatus().equals(TicketStatus.CLOSED)) {
            throw new ClosedTicketCommentException(
                    "Reporters cannot comment on CLOSED tickets."
            );
        }

        Comment comment = new Comment(commandInput.getUsername(),
                commandInput.getComment(), commandInput.getTimestamp());

        if (comment.getContent().length() < 10) {
            throw new CommentLengthException(
                    "Comment must be at least 10 characters long."
            );
        }

        if (user.getRole().equals(Role.DEVELOPER) &&
                !user.getUsername().equals(ticket.getAssignedTo())) {
            throw new UnassignedTicketCommentException(
                    "Ticket " + ticket.getId() +
                            " is not assigned to the developer " + user.getUsername() + "."
            );
        }

        if (user.getRole().equals(Role.REPORTER) &&
                !user.getUsername().equals(ticket.getReportedBy())) {
            throw new UnreportedTicketCommentException(
                    "Reporter " + user.getUsername() +
                            " cannot comment on ticket " + ticket.getId() + "."
            );
        }

        if (ticket.getComments() == null) {
            ticket.setComments(new ArrayList<>());
        }
        ticket.getComments().add(comment);
    }
}
