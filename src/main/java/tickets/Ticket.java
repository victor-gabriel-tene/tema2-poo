package tickets;

public abstract class Ticket {
    public enum Impact {
        S,
        M,
        L,
        XL
    }

    public enum Priority {
        LOW,
        MEDIUM,
        HIGH,
        CRITICAL
    }

    public enum Status {
        OPEN,
        IN_PROGRESS,
        RESOLVED,
        CLOSED
    }

    public enum Expertise {
        FRONTEND,
        BACKEND,
        DEVOPS,
        DESIGN,
        DB
    }

    private int id;
    private String type;
    private String title;
    private Priority businessPriority;
    private Status status;
    private Expertise expertiseArea;
    private String description;
    private String reportedBy;
}
