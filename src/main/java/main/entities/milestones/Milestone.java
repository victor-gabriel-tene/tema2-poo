package main.entities.milestones;

import main.enums.MilestoneStatus;

import java.time.LocalDate;
import java.util.List;

public class Milestone {
    private String name;
    private List<String> blockingFor;
    private LocalDate dueDate;
    private List<Integer> tickets;
    private List<String> assignedDevs;
    private String createdBy;
    private MilestoneStatus status;
    private Boolean isBlocked;
    private Integer daysUntilDue;
    private Integer overdueBy;
    private List<Integer> openTickets;
    private List<Integer> closedTickets;
    private Double completionPercentage;
    private Repartition repartition;
}
