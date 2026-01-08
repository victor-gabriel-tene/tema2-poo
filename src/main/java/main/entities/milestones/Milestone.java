package main.entities.milestones;

import lombok.Getter;
import lombok.Setter;
import main.enums.MilestoneStatus;
import main.processing.notifications.NotificationsPublisher;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
public class Milestone extends NotificationsPublisher {
    private String name;
    private List<String> blockingFor;
    private LocalDate dueDate;
    private LocalDate createdAt;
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
    private List<Repartition> repartition;
}
