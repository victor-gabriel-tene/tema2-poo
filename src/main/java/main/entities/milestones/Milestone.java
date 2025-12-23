package main.entities.milestones;

import java.util.Date;

public class Milestone {
    private String name;
    private String[] blockingFor;
    private Date dueDate;
    private int[] tickets;
    private String[] assignedDevs;
}
