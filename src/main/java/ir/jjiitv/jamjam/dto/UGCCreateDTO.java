package ir.jjiitv.jamjam.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UGCCreateDTO {

    @NotBlank(message = "عنوان الزامی است")
    private String title;

    @NotNull(message = "شناسه ویدیو الزامی است")
    private Long videoId;
}
