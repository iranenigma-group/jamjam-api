package ir.jjiitv.jamjam.services;

import ir.jjiitv.jamjam.entities.Quiz;
import ir.jjiitv.jamjam.repositories.QuizRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class QuizService {

    private final QuizRepository quizRepository;

    public QuizService(QuizRepository quizRepository) {
        this.quizRepository = quizRepository;
    }

    public List<Quiz> getAllQuizzes() {
        return quizRepository.findAll();
    }

    public Quiz getQuizById(Long id) {
        return quizRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Quiz not found"));
    }

    public Optional<Quiz> getById(Long id) {

        return quizRepository.findById(id);
    }


    public Page<Quiz> getAllQuizzes(Pageable pageable, String search) {
        if (search == null || search.trim().isEmpty()) {
            return quizRepository.findAll(pageable);
        } else {
            return quizRepository.findByCategoryContainingIgnoreCase(search, pageable);
        }
    }


    public Quiz createQuiz(Quiz quiz) {
        return quizRepository.save(quiz);
    }

    public Quiz updateQuiz(Long id, Quiz quizDetails) {
        return quizRepository.findById(id)
                .map(quiz -> {
                    quiz.setCategory(quizDetails.getCategory());
                    quiz.setTimer(quizDetails.getTimer());
                    quiz.setVideoObject(quizDetails.getVideoObject());
                    quiz.setPoster(quizDetails.getPoster());
                    return quizRepository.save(quiz);
                }).orElseThrow(() -> new RuntimeException("Quiz not found with id " + id));
    }

    public void deleteQuiz(Long id) {
        quizRepository.deleteById(id);
    }

}
