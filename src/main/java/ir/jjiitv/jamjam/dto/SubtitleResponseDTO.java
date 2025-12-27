package ir.jjiitv.jamjam.dto;

import ir.jjiitv.jamjam.entities.Subtitle;
import lombok.Data;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Data
public class SubtitleResponseDTO {
    private Long id;
    private String language;
    private String file;
    private Long objectId; // ID of the associated object

    public static SubtitleResponseDTO fromEntity(Subtitle subtitle) {
        SubtitleResponseDTO dto = new SubtitleResponseDTO();
        dto.setId(subtitle.getId());
        dto.setLanguage(subtitle.getLanguage());
        dto.setFile(subtitle.getFile());
        if (subtitle.getObject() != null) {
            try {
                // Assuming your associated entity is renamed to MyObject and has a getId() method.
                dto.setObjectId(( subtitle.getObject()).getId());
            } catch (ClassCastException e) {
                dto.setObjectId(null);
            }
        }
        return dto;
    }

    // Static helper method to convert a list of Subtitle entities into a list of DTOs.
    public static List<SubtitleResponseDTO> fromEntities(List<Subtitle> subtitles) {
        if (subtitles == null) {
            return Collections.emptyList();
        }
        return subtitles.stream()
                .map(SubtitleResponseDTO::fromEntity)
                .collect(Collectors.toList());
    }
}
