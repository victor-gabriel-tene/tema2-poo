package main.entities.tickets;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import main.enums.TicketStatus;

import java.time.LocalDate;

@Setter
@Getter
@Builder
public class Action {
    // specific fields
    private String milestone;
    private TicketStatus fromStatus;
    private TicketStatus toStatus;
    private String fromDeveloper;

    // common fields
    private String by;
    private LocalDate timestamp;
    private String action;
}
