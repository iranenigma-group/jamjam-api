package ir.jjiitv.jamjam.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class LikeDTO {

    @NotNull(message = "ویدیو الزامی است")
    private Long videoId;
}