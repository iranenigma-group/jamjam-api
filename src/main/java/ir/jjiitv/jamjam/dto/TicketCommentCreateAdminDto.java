package ir.jjiitv.jamjam.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class TicketCommentCreateAdminDto {
    @NotBlank
    private String text;

    @NotNull
    private Long ticketId;

}
