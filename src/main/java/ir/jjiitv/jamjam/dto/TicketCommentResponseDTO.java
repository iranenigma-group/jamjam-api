package ir.jjiitv.jamjam.dto;

import ir.jjiitv.jamjam.entities.TicketComment;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class TicketCommentResponseDTO {
    private Long id;
    private String text;
    private LocalDateTime createdDate;
    private Long userId;
    private Long adminId;
//    private Boolean isStaff;

    public static TicketCommentResponseDTO fromEntity(TicketComment comment) {
        TicketCommentResponseDTO dto = new TicketCommentResponseDTO();
        dto.setId(comment.getId());
        dto.setText(comment.getText());
        dto.setCreatedDate(comment.getCreatedAt());
        dto.setUserId(comment.getUser() != null ? comment.getUser().getId() : null);
        dto.setAdminId(comment.getAdmin() != null ? comment.getAdmin().getId() : null);

//        dto.setIsStaff(comment.getUser().isStaff());
        return dto;
    }
}
