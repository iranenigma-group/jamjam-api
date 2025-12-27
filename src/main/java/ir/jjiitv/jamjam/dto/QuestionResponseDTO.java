package ir.jjiitv.jamjam.dto;

import ir.jjiitv.jamjam.entities.Question;
import lombok.Data;

@Data
public class QuestionResponseDTO {
    private Long id;
    private String question;
    private Integer answer;
    private String one;
    private String two;
    private String three;
    private String four;
    private Integer timestampSeconds;
    private String timestampInput;
    // Include additional fields as needed

    public static QuestionResponseDTO fromEntity(Question question) {
        QuestionResponseDTO dto = new QuestionResponseDTO();
        dto.setId(question.getId());
        dto.setQuestion(question.getQuestion());
        dto.setAnswer(question.getAnswer());
        dto.setOne(question.getOne());
        dto.setTwo(question.getTwo());
        dto.setThree(question.getThree());
        dto.setFour(question.getFour());
        dto.setTimestampSeconds(question.getTimestampSeconds());
        dto.setTimestampInput(question.getTimestampInput());
        return dto;
    }
}
