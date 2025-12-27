package ir.jjiitv.jamjam.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class TicketCommentCreateDTO {
    @NotBlank(message = "متن نظر الزامی است")
    private String text;
}
