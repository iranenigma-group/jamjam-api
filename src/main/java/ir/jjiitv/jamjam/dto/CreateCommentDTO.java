package ir.jjiitv.jamjam.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateCommentDTO {
    @NotBlank(message = "متن نظر الزامی است")
    private String content;

    @NotNull(message = "شناسه ویدیو الزامی است")
    private Long videoId;
}
