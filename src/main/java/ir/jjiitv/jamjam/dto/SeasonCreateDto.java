package ir.jjiitv.jamjam.dto;


import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class SeasonCreateDto {
    @NotBlank
    private String name;
    private Integer number = 1;
}