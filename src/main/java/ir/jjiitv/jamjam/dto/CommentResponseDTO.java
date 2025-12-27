package ir.jjiitv.jamjam.dto;

import ir.jjiitv.jamjam.entities.Comment;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class CommentResponseDTO {
    private Long id;
    private String content;
    private String username;
    private LocalDateTime createdAt;

    public static CommentResponseDTO fromEntity(Comment comment) {
        CommentResponseDTO dto = new CommentResponseDTO();
        dto.setId(comment.getId());
        dto.setContent(comment.getBody());
        dto.setUsername(comment.getUser().getUsername());
        dto.setCreatedAt(comment.getDateAdded());
        return dto;
    }
}
