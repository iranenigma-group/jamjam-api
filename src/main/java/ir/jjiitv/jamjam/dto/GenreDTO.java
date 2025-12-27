package ir.jjiitv.jamjam.dto;

import ir.jjiitv.jamjam.entities.Genre;
import lombok.Data;

@Data
public class GenreDTO {
    private String name;
    private String slug;

    public static GenreDTO fromEntity(Genre genre) {
        GenreDTO dto = new GenreDTO();
        dto.setName(genre.getName());
        dto.setSlug(genre.getSlug());
        return dto;
    }
}
