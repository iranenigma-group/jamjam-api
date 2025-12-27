package ir.jjiitv.jamjam.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class FeedbackCreateDTO {

    @NotNull(message = "شناسه برنامه الزامی است")
    private Long programId;

    @NotNull(message = "امتیاز الزامی است")
    private Integer rate;
}
