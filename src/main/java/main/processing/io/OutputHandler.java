package main.processing.io;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import fileio.CommandInput;
import lombok.Getter;
import lombok.Setter;
import main.entities.comments.Comment;
import main.entities.milestones.Milestone;
import main.entities.tickets.Ticket;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

@Setter
@Getter
public class OutputHandler {
    private CommandInput commandInput;
    private final List<ObjectNode> outputs;
    private static final ObjectMapper MAPPER = new ObjectMapper();

    public OutputHandler(List<ObjectNode> outputs) {
        this.outputs = outputs;
    }

    public void errorOutput(String errorMessage) {
        ObjectNode node = MAPPER.createObjectNode();
        node.put("command", commandInput.getCommand());
        node.put("username", commandInput.getUsername());
        node.put("timestamp", String.valueOf(commandInput.getTimestamp()));
        node.put("error", errorMessage);
        outputs.add(node);
    }

    public void viewTicketsOutput(List<Ticket> tickets) {
        ObjectNode node = MAPPER.createObjectNode();

        node.put("command", commandInput.getCommand());
        node.put("username", commandInput.getUsername());
        node.put("timestamp", String.valueOf(commandInput.getTimestamp()));

        ArrayNode ticketNodes = MAPPER.createArrayNode();
        for (Ticket ticket : tickets) {
            ObjectNode ticketNode = MAPPER.createObjectNode();

            ticketNode.put("id", ticket.getId());
            ticketNode.put("type", String.valueOf(ticket.getType()));
            ticketNode.put("title", ticket.getTitle());
            ticketNode.put("businessPriority", Objects.toString(ticket.getBusinessPriority()));
            ticketNode.put("status", Objects.toString(ticket.getStatus()));
            ticketNode.put("createdAt", Objects.toString(ticket.getCreatedAt()));
            ticketNode.put("assignedAt", Objects.toString(ticket.getAssignedAt(), ""));
            ticketNode.put("solvedAt", Objects.toString(ticket.getSolvedAt(), ""));
            ticketNode.put("assignedTo", Objects.toString(ticket.getAssignedTo(), ""));
            ticketNode.put("reportedBy", Objects.toString(ticket.getReportedBy(), ""));

            ArrayNode commentNodes = MAPPER.createArrayNode();
            if (ticket.getComments() != null) {
                for (Comment comment : ticket.getComments()) {
                    ObjectNode commentNode = MAPPER.createObjectNode();

                    commentNode.put("author", comment.getAuthor());
                    commentNode.put("content", comment.getContent());
                    commentNode.put("createdAt", Objects.toString(comment.getCreatedAt()));

                    commentNodes.add(commentNode);
                }
            }
            ticketNode.set("comments", commentNodes);

            ticketNodes.add(ticketNode);
        }
        node.set("tickets", ticketNodes);

        outputs.add(node);
    }

    public void viewMilestonesOutput(List<Milestone> milestones) {
        ObjectNode node = MAPPER.createObjectNode();

        node.put("command", commandInput.getCommand());
        node.put("username", commandInput.getUsername());
        node.put("timestamp", String.valueOf(commandInput.getTimestamp()));

        ArrayNode milestoneNodes = MAPPER.createArrayNode();
        for (Milestone milestone : milestones) {
            ObjectNode milestoneNode = MAPPER.createObjectNode();

            milestoneNode.put("name", milestone.getName());
            milestoneNode.putPOJO("blockingFor", milestone.getBlockingFor());
            milestoneNode.put("dueDate", Objects.toString(milestone.getDueDate()));
            milestoneNode.put("createdAt", Objects.toString(milestone.getCreatedAt()));
            milestoneNode.putPOJO("tickets", milestone.getTickets());
            milestoneNode.putPOJO("assignedDevs", milestone.getAssignedDevs());
            milestoneNode.put("createdBy", milestone.getCreatedBy());
            milestoneNode.put("status", Objects.toString(milestone.getStatus()));
            milestoneNode.put("isBlocked", milestone.getIsBlocked());
            milestoneNode.put("daysUntilDue", milestone.getDaysUntilDue());
            milestoneNode.put("overdueBy", milestone.getOverdueBy());
            milestoneNode.putPOJO("openTickets", milestone.getOpenTickets());
            milestoneNode.putPOJO("closedTickets", milestone.getClosedTickets());
            milestoneNode.put("completionPercentage", milestone.getCompletionPercentage());
            milestoneNode.putPOJO("repartition", milestone.getRepartition());

            milestoneNodes.add(milestoneNode);
        }
        node.set("milestones", milestoneNodes);

        outputs.add(node);
    }

    public void viewAssignedTicketsOutput(List<Ticket> assignedTickets) {
        ObjectNode node = MAPPER.createObjectNode();

        node.put("command", commandInput.getCommand());
        node.put("username", commandInput.getUsername());
        node.put("timestamp", String.valueOf(commandInput.getTimestamp()));

        ArrayNode assignedTicketNodes = MAPPER.createArrayNode();
        for (Ticket assignedTicket : assignedTickets) {
            ObjectNode  assignedTicketNode = MAPPER.createObjectNode();

            assignedTicketNode.put("id", assignedTicket.getId());
            assignedTicketNode.put("type",
                    Objects.toString(assignedTicket.getType()));
            assignedTicketNode.put("title",  assignedTicket.getTitle());
            assignedTicketNode.put("businessPriority",
                    Objects.toString(assignedTicket.getBusinessPriority()));
            assignedTicketNode.put("status",
                    Objects.toString(assignedTicket.getStatus()));
            assignedTicketNode.put("createdAt",
                    Objects.toString(assignedTicket.getCreatedAt(), ""));
            assignedTicketNode.put("assignedAt",
                    Objects.toString(assignedTicket.getAssignedAt(), ""));
            assignedTicketNode.put("reportedBy",
                    Objects.toString(assignedTicket.getReportedBy(), ""));

            ArrayNode commentNodes = MAPPER.createArrayNode();
            if (assignedTicket.getComments() != null) {
                for (Comment comment : assignedTicket.getComments()) {
                    ObjectNode commentNode = MAPPER.createObjectNode();

                    commentNode.put("author", comment.getAuthor());
                    commentNode.put("content", comment.getContent());
                    commentNode.put("createdAt", String.valueOf(comment.getCreatedAt()));

                    commentNodes.add(commentNode);
                }
            }
            assignedTicketNode.set("comments", commentNodes);

            assignedTicketNodes.add(assignedTicketNode);
        }
        node.set("assignedTickets", assignedTicketNodes);

        outputs.add(node);
    }
}
