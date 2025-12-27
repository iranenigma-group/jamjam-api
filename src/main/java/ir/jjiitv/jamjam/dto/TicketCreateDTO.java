package ir.jjiitv.jamjam.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class TicketCreateDTO {
    @NotBlank(message = "عنوان تیکت الزامی است")
    private String title;

    @NotBlank(message = "شرح مشکل الزامی است")
    private String issueDescription;

    @NotNull(message = "شناسه ویدیو الزامی است")
    private Long programId;
}
