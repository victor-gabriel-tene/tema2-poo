package main.entities.milestones;

import lombok.Getter;
import lombok.Setter;
import main.enums.MilestoneStatus;
import main.processing.notifications.NotificationsPublisher;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Defines a milestone.
 */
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

    public Milestone() { }

    /**
     * Copies another milestone to the current one.
     * @param copy the copied milestone.
     */
    public Milestone(final Milestone copy) {
        this.name = copy.getName();
        this.blockingFor = new ArrayList<>(copy.getBlockingFor());
        this.dueDate = copy.getDueDate();
        this.createdAt = copy.getCreatedAt();
        this.tickets = new ArrayList<>(copy.getTickets());
        this.assignedDevs = new ArrayList<>(copy.getAssignedDevs());
        this.createdBy = copy.getCreatedBy();
        this.status = copy.getStatus();
        this.isBlocked = copy.getIsBlocked();
        this.daysUntilDue = copy.getDaysUntilDue();
        this.overdueBy = copy.getOverdueBy();
        this.openTickets = new ArrayList<>(copy.getOpenTickets());
        this.closedTickets = new ArrayList<>(copy.getClosedTickets());
        this.completionPercentage = copy.getCompletionPercentage();

        this.repartition = new ArrayList<>();
        for (Repartition copyRepartition : copy.getRepartition()) {
            this.repartition.add(
                    new Repartition(copyRepartition.getDeveloper(),
                            new ArrayList<>(copyRepartition.getAssignedTickets()))
            );
        }
    }
}
