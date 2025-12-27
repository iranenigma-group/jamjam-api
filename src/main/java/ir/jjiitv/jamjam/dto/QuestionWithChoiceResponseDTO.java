package ir.jjiitv.jamjam.dto;

import ir.jjiitv.jamjam.entities.Question;
import ir.jjiitv.jamjam.entities.Quiz;
import lombok.Data;

@Data
public class QuestionWithChoiceResponseDTO {
    private Long id;
    private String question;
    private Integer answer;
    private String one;
    private String two;
    private String three;
    private String four;
    private Integer timestampSeconds;
    private String timestampInput;

    private ChoiceDTO choice; // nested quiz summary

    @Data
    public static class ChoiceDTO {
        private Long id;
        private String category;
        private Integer timer;
        private String videoObject;
        private String videoObjectUrl;
        private String poster;
        private String posterUrl;

        public static ChoiceDTO fromEntity(Quiz quiz) {
            if (quiz == null) return null;
            ChoiceDTO dto = new ChoiceDTO();
            dto.setId(quiz.getId());
            dto.setCategory(quiz.getCategory());
            dto.setTimer(quiz.getTimer());
            dto.setVideoObject(quiz.getVideoObject());
            // If your entity exposes full URLs like in QuizResponseDTO:
            try {
                dto.setVideoObjectUrl(quiz.getFullVideoObject());
            } catch (Exception ignored) { /* optional if method not present */ }
            dto.setPoster(quiz.getPoster());
            try {
                dto.setPosterUrl(quiz.getFullPoster());
            } catch (Exception ignored) { /* optional if method not present */ }
            return dto;
        }
    }

    public static QuestionWithChoiceResponseDTO fromEntity(Question question) {
        QuestionWithChoiceResponseDTO dto = new QuestionWithChoiceResponseDTO();
        dto.setId(question.getId());
        dto.setQuestion(question.getQuestion());
        dto.setAnswer(question.getAnswer());
        dto.setOne(question.getOne());
        dto.setTwo(question.getTwo());
        dto.setThree(question.getThree());
        dto.setFour(question.getFour());
        dto.setTimestampSeconds(question.getTimestampSeconds());
        dto.setTimestampInput(question.getTimestampInput());
        dto.setChoice(ChoiceDTO.fromEntity(question.getChoice()));
        return dto;
    }
}
