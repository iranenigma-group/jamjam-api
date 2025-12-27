package ir.jjiitv.jamjam.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class TicketCreateAdminDto {

    private Long ticketId;
    @NotBlank
    private String title;

    @NotBlank
    private String issueDescription;

    // Defaults to false
    private Boolean completedStatus = false;
    private LocalDateTime resolvedDate;

    // Foreign key: program is a Video entity
    @NotNull
    private Long programId;

    // Foreign key: ticket owner
    @NotNull
    private Long userId;

    // Optional: staff member who resolved the ticket; may be null during creation
    private Long resolvedById;

}
