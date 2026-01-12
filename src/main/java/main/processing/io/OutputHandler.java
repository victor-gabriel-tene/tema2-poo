package main.processing.io;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import fileio.CommandInput;
import lombok.Getter;
import lombok.Setter;
import main.entities.Workflow;
import main.entities.comments.Comment;
import main.entities.milestones.Milestone;
import main.entities.tickets.Action;
import main.entities.tickets.Ticket;
import main.entities.users.User;
import main.entities.users.types.Developer;
import main.enums.*;
import main.processing.reports.DeveloperReport;
import main.processing.reports.TicketsReport;

import java.util.*;

@Setter
@Getter
public class OutputHandler {
    private CommandInput commandInput;
    private Workflow workflow;
    private final List<ObjectNode> outputs;
    private static final ObjectMapper MAPPER = new ObjectMapper();

    public OutputHandler(List<ObjectNode> outputs, Workflow workflow) {
        this.outputs = outputs;
        this.workflow = workflow;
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
            ticketNode.put("businessPriority", String.valueOf(ticket.getBusinessPriority()));
            ticketNode.put("status", String.valueOf(ticket.getStatus()));
            ticketNode.put("createdAt", String.valueOf(ticket.getCreatedAt()));
            ticketNode.put("assignedAt", Objects.toString(ticket.getAssignedAt(), ""));
            ticketNode.put("solvedAt", Objects.toString(ticket.getSolvedAt(), ""));
            ticketNode.put("assignedTo", Objects.toString(ticket.getAssignedTo(), ""));
            ticketNode.put("reportedBy", Objects.toString(ticket.getReportedBy(), ""));

            ArrayNode commentNodes = MAPPER.createArrayNode();
            for (Comment comment : ticket.getComments()) {
                ObjectNode commentNode = MAPPER.createObjectNode();

                commentNode.put("author", comment.getAuthor());
                commentNode.put("content", comment.getContent());
                commentNode.put("createdAt", String.valueOf(comment.getCreatedAt()));

                commentNodes.add(commentNode);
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
            milestoneNode.put("dueDate", String.valueOf(milestone.getDueDate()));
            milestoneNode.put("createdAt", String.valueOf(milestone.getCreatedAt()));
            milestoneNode.putPOJO("tickets", milestone.getTickets());
            milestoneNode.putPOJO("assignedDevs", milestone.getAssignedDevs());
            milestoneNode.put("createdBy", milestone.getCreatedBy());
            milestoneNode.put("status", String.valueOf(milestone.getStatus()));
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
                    String.valueOf(assignedTicket.getType()));
            assignedTicketNode.put("title",  assignedTicket.getTitle());
            assignedTicketNode.put("businessPriority",
                    String.valueOf(assignedTicket.getBusinessPriority()));
            assignedTicketNode.put("status",
                    String.valueOf(assignedTicket.getStatus()));
            assignedTicketNode.put("createdAt",
                    Objects.toString(assignedTicket.getCreatedAt(), ""));
            assignedTicketNode.put("assignedAt",
                    Objects.toString(assignedTicket.getAssignedAt(), ""));
            assignedTicketNode.put("reportedBy",
                    Objects.toString(assignedTicket.getReportedBy(), ""));

            ArrayNode commentNodes = MAPPER.createArrayNode();
            for (Comment comment : assignedTicket.getComments()) {
                ObjectNode commentNode = MAPPER.createObjectNode();

                commentNode.put("author", comment.getAuthor());
                commentNode.put("content", comment.getContent());
                commentNode.put("createdAt", String.valueOf(comment.getCreatedAt()));

                commentNodes.add(commentNode);
            }
            assignedTicketNode.set("comments", commentNodes);

            assignedTicketNodes.add(assignedTicketNode);
        }
        node.set("assignedTickets", assignedTicketNodes);

        outputs.add(node);
    }

    public void viewTicketHistoryOutput(List<Ticket> tickets) {
        ObjectNode node = MAPPER.createObjectNode();

        node.put("command", commandInput.getCommand());
        node.put("username", commandInput.getUsername());
        node.put("timestamp", String.valueOf(commandInput.getTimestamp()));

        ArrayNode ticketsNode = MAPPER.createArrayNode();
        for (Ticket ticket : tickets) {
            ObjectNode ticketNode = MAPPER.createObjectNode();

            ticketNode.put("id", ticket.getId());
            ticketNode.put("title",  ticket.getTitle());
            ticketNode.put("status", String.valueOf(ticket.getStatus()));

            ArrayNode actionsNode = MAPPER.createArrayNode();
            for (Action action : ticket.getActions()) {
                ObjectNode actionNode = MAPPER.createObjectNode();

                switch (action.getAction()) {
                    case "STATUS_CHANGED" -> {
                        actionNode.put("from", String.valueOf(action.getFromStatus()));
                        actionNode.put("to", String.valueOf(action.getToStatus()));
                    }
                    case "ADDED_TO_MILESTONE" ->
                            actionNode.put("milestone", action.getMilestone());
                    case "REMOVED_FROM_DEV" ->
                            actionNode.put("from", action.getFromDeveloper());
                }

                switch (action.getAction()) {
                    case "ASSIGNED", "DE-ASSIGNED", "STATUS_CHANGED", "ADDED_TO_MILESTONE" -> {
                        actionNode.put("by", action.getBy());
                        actionNode.put("timestamp", String.valueOf(action.getTimestamp()));
                        actionNode.put("action", action.getAction());
                    }
                    case "REMOVED_FROM_DEV" -> {
                        actionNode.put("timestamp", String.valueOf(action.getTimestamp()));
                        actionNode.put("action", action.getAction());
                        actionNode.put("by", action.getBy());
                    }
                }

                actionsNode.add(actionNode);
            }
            ticketNode.set("actions", actionsNode);

            ArrayNode commentNodes = MAPPER.createArrayNode();
            for (Comment comment : ticket.getComments()) {
                ObjectNode commentNode = MAPPER.createObjectNode();

                commentNode.put("author", comment.getAuthor());
                commentNode.put("content", comment.getContent());
                commentNode.put("createdAt", String.valueOf(comment.getCreatedAt()));

                commentNodes.add(commentNode);
            }
            ticketNode.set("comments", commentNodes);

            ticketsNode.add(ticketNode);
        }
        node.set("ticketHistory", ticketsNode);

        outputs.add(node);
    }

    public void ticketSearchOutput(List<Ticket> tickets, HashMap<Ticket, List<String>> matchingKeywords) {
        ObjectNode node = MAPPER.createObjectNode();

        node.put("command", commandInput.getCommand());
        node.put("username", commandInput.getUsername());
        node.put("timestamp", String.valueOf(commandInput.getTimestamp()));
        node.put("searchType", String.valueOf(commandInput.getFilters().getSearchType()));

        ArrayNode resultNodes = MAPPER.createArrayNode();
        for (Ticket ticket : tickets) {
            ObjectNode ticketNode = MAPPER.createObjectNode();

            ticketNode.put("id", ticket.getId());
            ticketNode.put("type", String.valueOf(ticket.getType()));
            ticketNode.put("title", ticket.getTitle());
            ticketNode.put("businessPriority", String.valueOf(ticket.getBusinessPriority()));
            ticketNode.put("status", String.valueOf(ticket.getStatus()));
            ticketNode.put("createdAt", String.valueOf(ticket.getCreatedAt()));
            ticketNode.put("solvedAt", Objects.toString(ticket.getSolvedAt(), ""));
            ticketNode.put("reportedBy", Objects.toString(ticket.getReportedBy(), ""));

            User user = workflow.findUser(commandInput.getUsername());
            if (user.getRole().equals(Role.MANAGER)) {
                ticketNode.putPOJO("matchingWords", matchingKeywords.get(ticket) != null ?
                                matchingKeywords.get(ticket) : Collections.emptyList());
            }

            resultNodes.add(ticketNode);
        }
        node.set("results", resultNodes);

        outputs.add(node);
    }

    public void developerSearchOutput(List<Developer> developers) {
        ObjectNode node = MAPPER.createObjectNode();

        node.put("command", commandInput.getCommand());
        node.put("username", commandInput.getUsername());
        node.put("timestamp", String.valueOf(commandInput.getTimestamp()));
        node.put("searchType", String.valueOf(commandInput.getFilters().getSearchType()));

        ArrayNode resultNodes = MAPPER.createArrayNode();
        for (Developer developer : developers) {
            ObjectNode developerNode = MAPPER.createObjectNode();

            developerNode.put("username", developer.getUsername());
            developerNode.put("expertiseArea", String.valueOf(developer.getExpertiseArea()));
            developerNode.put("seniority", String.valueOf(developer.getSeniority()));
            developerNode.put("performanceScore", developer.getPerformanceScore());
            developerNode.put("hireDate", String.valueOf(developer.getHireDate()));

            resultNodes.add(developerNode);
        }
        node.set("results", resultNodes);

        outputs.add(node);
    }

    public void viewNotificationsOutput(List<String> notifications) {
        ObjectNode node = MAPPER.createObjectNode();

        node.put("command", commandInput.getCommand());
        node.put("username", commandInput.getUsername());
        node.put("timestamp", String.valueOf(commandInput.getTimestamp()));
        node.putPOJO("notifications", new ArrayList<>(notifications));

        outputs.add(node);
    }

    public void reportOutput(TicketsReport report) {
        ObjectNode node = MAPPER.createObjectNode();

        node.put("command", commandInput.getCommand());
        node.put("username", commandInput.getUsername());
        node.put("timestamp", String.valueOf(commandInput.getTimestamp()));

        ObjectNode reportNode = MAPPER.createObjectNode();
        reportNode.put("totalTickets", report.getTotalTickets());

        ObjectNode ticketsByTypeNode = MAPPER.createObjectNode();
        ticketsByTypeNode.put("BUG", report.getBugs());
        ticketsByTypeNode.put("FEATURE_REQUEST", report.getFeatureRequests());
        ticketsByTypeNode.put("UI_FEEDBACK", report.getUiFeedbacks());
        reportNode.set("ticketsByType", ticketsByTypeNode);

        ObjectNode ticketsByPriorityNode = MAPPER.createObjectNode();
        ticketsByPriorityNode.put("LOW", report.getLowTickets());
        ticketsByPriorityNode.put("MEDIUM", report.getMediumTickets());
        ticketsByPriorityNode.put("HIGH", report.getHighTickets());
        ticketsByPriorityNode.put("CRITICAL", report.getCriticalTickets());
        reportNode.set("ticketsByPriority", ticketsByPriorityNode);

        ObjectNode reportResultNode = MAPPER.createObjectNode();
        switch (report.getType()) {
            case CUSTOMER_IMPACT, RESOLUTION_EFFICIENCY -> {
                reportResultNode.put("BUG", report.getBugScore());
                reportResultNode.put("FEATURE_REQUEST", report.getFeatureRequestScore());
                reportResultNode.put("UI_FEEDBACK", report.getUiFeedbackScore());
            }
            case TICKET_RISK -> {
                reportResultNode.put("BUG", report.getBugText());
                reportResultNode.put("FEATURE_REQUEST", report.getFeatureRequestText());
                reportResultNode.put("UI_FEEDBACK", report.getUiFeedbackText());
            }
        }
        switch (report.getType()) {
            case CUSTOMER_IMPACT -> reportNode.set("customerImpactByType", reportResultNode);
            case RESOLUTION_EFFICIENCY -> reportNode.set("efficiencyByType", reportResultNode);
            case TICKET_RISK -> reportNode.set("riskByType", reportResultNode);
        }

        node.set("report", reportNode);

        outputs.add(node);
    }

    public void appStabilityReportOutput(TicketsReport ticketRiskReport, TicketsReport customerImpactReport,
                                         AppStability stability) {
        ObjectNode node = MAPPER.createObjectNode();

        node.put("command", commandInput.getCommand());
        node.put("username", commandInput.getUsername());
        node.put("timestamp", String.valueOf(commandInput.getTimestamp()));

        ObjectNode reportNode = MAPPER.createObjectNode();
        reportNode.put("totalOpenTickets", ticketRiskReport.getTotalTickets());

        ObjectNode ticketsByTypeNode = MAPPER.createObjectNode();
        ticketsByTypeNode.put("BUG", ticketRiskReport.getBugs());
        ticketsByTypeNode.put("FEATURE_REQUEST", ticketRiskReport.getFeatureRequests());
        ticketsByTypeNode.put("UI_FEEDBACK", ticketRiskReport.getUiFeedbacks());
        reportNode.set("openTicketsByType", ticketsByTypeNode);

        ObjectNode ticketsByPriorityNode = MAPPER.createObjectNode();
        ticketsByPriorityNode.put("LOW", ticketRiskReport.getLowTickets());
        ticketsByPriorityNode.put("MEDIUM", ticketRiskReport.getMediumTickets());
        ticketsByPriorityNode.put("HIGH", ticketRiskReport.getHighTickets());
        ticketsByPriorityNode.put("CRITICAL", ticketRiskReport.getCriticalTickets());
        reportNode.set("openTicketsByPriority", ticketsByPriorityNode);

        ObjectNode riskByTypeNode = MAPPER.createObjectNode();
        riskByTypeNode.put("BUG", ticketRiskReport.getBugText());
        riskByTypeNode.put("FEATURE_REQUEST", ticketRiskReport.getFeatureRequestText());
        riskByTypeNode.put("UI_FEEDBACK", ticketRiskReport.getUiFeedbackText());
        reportNode.set("riskByType", riskByTypeNode);

        ObjectNode impactByTypeNode = MAPPER.createObjectNode();
        impactByTypeNode.put("BUG", customerImpactReport.getBugScore());
        impactByTypeNode.put("FEATURE_REQUEST", customerImpactReport.getFeatureRequestScore());
        impactByTypeNode.put("UI_FEEDBACK", customerImpactReport.getUiFeedbackScore());
        reportNode.set("impactByType", impactByTypeNode);

        reportNode.put("appStability", String.valueOf(stability));

        node.set("report", reportNode);

        outputs.add(node);
    }

    public void performanceReportOutput(List<DeveloperReport> reports) {
        ObjectNode node = MAPPER.createObjectNode();

        node.put("command", commandInput.getCommand());
        node.put("username", commandInput.getUsername());
        node.put("timestamp", String.valueOf(commandInput.getTimestamp()));

        ArrayNode reportsNode = MAPPER.createArrayNode();
        for (DeveloperReport report : reports) {
            ObjectNode reportNode = MAPPER.createObjectNode();

            reportNode.put("username", report.getUsername());
            reportNode.put("closedTickets", report.getClosedTickets());
            reportNode.put("averageResolutionTime", report.getAverageResolutionTime());
            reportNode.put("performanceScore", report.getPerformanceScore());
            reportNode.put("seniority", String.valueOf(report.getSeniority()));

            reportsNode.add(reportNode);
        }

        node.set("report", reportsNode);

        outputs.add(node);
    }
}
