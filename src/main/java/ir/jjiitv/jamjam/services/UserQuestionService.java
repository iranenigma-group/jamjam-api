package ir.jjiitv.jamjam.services;

import ir.jjiitv.jamjam.dto.UserQuestionResponseDTO;
import ir.jjiitv.jamjam.entities.Question;
import ir.jjiitv.jamjam.entities.User;
import ir.jjiitv.jamjam.entities.UserQuestion;
import ir.jjiitv.jamjam.repositories.QuestionRepository;
import ir.jjiitv.jamjam.repositories.UserQuestionRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UserQuestionService {

    private final UserQuestionRepository userQuestionRepository;
    private final QuestionRepository questionRepository;

    public UserQuestionService(UserQuestionRepository userQuestionRepository, QuestionRepository questionRepository) {
        this.userQuestionRepository = userQuestionRepository;
        this.questionRepository = questionRepository;
    }

    // Retrieves all UserQuestion records for a user and computes the latest question ID once.
    public List<UserQuestionResponseDTO> getUserQuestions(User user) {
        List<UserQuestion> questions = userQuestionRepository.findByUser(user);
        Optional<UserQuestion> latestOpt = userQuestionRepository.findFirstByUserOrderByTimestampDesc(user);
        Long latestQuestionId = latestOpt.map(uq -> uq.getQuestion() != null ? uq.getQuestion().getId() : null).orElse(null);
        return questions.stream()
                .map(uq -> UserQuestionResponseDTO.fromEntity(uq, latestQuestionId))
                .collect(Collectors.toList());
    }

    // Creates a new UserQuestion for the given user.
    public UserQuestionResponseDTO createUserQuestion(User user, Long questionId, Boolean attempted, Boolean correct) {
        Question question = questionRepository.findById(questionId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Question not found"));
        UserQuestion userQuestion = new UserQuestion();
        userQuestion.setUser(user);
        userQuestion.setQuestion(question);
        userQuestion.setAttempted(attempted != null ? attempted : false);
        userQuestion.setCorrect(correct != null ? correct : false);
        userQuestion = userQuestionRepository.save(userQuestion);

        Optional<UserQuestion> latestOpt = userQuestionRepository.findFirstByUserOrderByTimestampDesc(user);
        Long latestQuestionId = latestOpt.map(uq -> uq.getQuestion() != null ? uq.getQuestion().getId() : null).orElse(null);
        return UserQuestionResponseDTO.fromEntity(userQuestion, latestQuestionId);
    }

    // Retrieves a specific UserQuestion for the user.
    public UserQuestionResponseDTO getUserQuestionById(User user, Long id) {
        UserQuestion userQuestion = userQuestionRepository.findByIdAndUser(id, user)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User question not found"));
        Optional<UserQuestion> latestOpt = userQuestionRepository.findFirstByUserOrderByTimestampDesc(user);
        Long latestQuestionId = latestOpt.map(uq -> uq.getQuestion() != null ? uq.getQuestion().getId() : null).orElse(null);
        return UserQuestionResponseDTO.fromEntity(userQuestion, latestQuestionId);
    }

    // Updates a specific UserQuestion.
    public UserQuestionResponseDTO updateUserQuestion(User user, Long id, Long questionId, Boolean attempted, Boolean correct) {
        UserQuestion userQuestion = userQuestionRepository.findByIdAndUser(id, user)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User question not found"));
        if (questionId != null) {
            Question question = questionRepository.findById(questionId)
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Question not found"));
            userQuestion.setQuestion(question);
        }
        if (attempted != null) {
            userQuestion.setAttempted(attempted);
        }
        if (correct != null) {
            userQuestion.setCorrect(correct);
        }
        userQuestion = userQuestionRepository.save(userQuestion);
        Optional<UserQuestion> latestOpt = userQuestionRepository.findFirstByUserOrderByTimestampDesc(user);
        Long latestQuestionId = latestOpt.map(uq -> uq.getQuestion() != null ? uq.getQuestion().getId() : null).orElse(null);
        return UserQuestionResponseDTO.fromEntity(userQuestion, latestQuestionId);
    }

    // Deletes a specific UserQuestion.
    public void deleteUserQuestion(User user, Long id) {
        UserQuestion userQuestion = userQuestionRepository.findByIdAndUser(id, user)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User question not found"));
        userQuestionRepository.delete(userQuestion);
    }


    //Admin routes :
    public Page<UserQuestion> getAllUserQuestions(Pageable pageable, String search) {
        if (search == null || search.trim().isEmpty()) {
            return userQuestionRepository.findAll(pageable);
        } else {
            return userQuestionRepository.findByQuestion_QuestionContainingIgnoreCaseOrUser_UsernameContainingIgnoreCase(
                    search, search, pageable);
        }
    }

    public Optional<UserQuestion> getUserQuestionById(Long id) {
        return userQuestionRepository.findById(id);
    }

    public UserQuestion createUserQuestion(UserQuestion userQuestion) {
        return userQuestionRepository.save(userQuestion);
    }

    public UserQuestion updateUserQuestion(Long id, UserQuestion userQuestionDetails) {
        return userQuestionRepository.findById(id)
                .map(uq -> {
                    uq.setAttempted(userQuestionDetails.getAttempted());
                    uq.setCorrect(userQuestionDetails.getCorrect());
                    uq.setQuestion(userQuestionDetails.getQuestion());
                    uq.setUser(userQuestionDetails.getUser());
                    return userQuestionRepository.save(uq);
                }).orElseThrow(() -> new RuntimeException("UserQuestion not found with id " + id));
    }

    public void deleteUserQuestion(Long id) {
        userQuestionRepository.deleteById(id);
    }

}
