package ir.jjiitv.jamjam.services;

import ir.jjiitv.jamjam.entities.Question;
import ir.jjiitv.jamjam.repositories.QuestionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class QuestionService {
    @Autowired
    private QuestionRepository questionRepository;

    public Page<Question> getAllQuestions(Pageable pageable, String search) {
        if (search == null || search.trim().isEmpty()) {
            return questionRepository.findAll(pageable);
        } else {
            return questionRepository.findByQuestionContainingIgnoreCase(search, pageable);
        }
    }

    public Optional<Question> getQuestionById(Long id) {
        return questionRepository.findById(id);
    }

    public Question createQuestion(Question question) {
        return questionRepository.save(question);
    }

    public Question updateQuestion(Long id, Question questionDetails) {
        return questionRepository.findById(id)
                .map(question -> {
                    question.setQuestion(questionDetails.getQuestion());
                    question.setAnswer(questionDetails.getAnswer());
                    question.setOne(questionDetails.getOne());
                    question.setTwo(questionDetails.getTwo());
                    question.setThree(questionDetails.getThree());
                    question.setFour(questionDetails.getFour());
                    question.setTimestampInput(questionDetails.getTimestampInput());
                    question.setChoice(questionDetails.getChoice());
                    return questionRepository.save(question);
                }).orElseThrow(() -> new RuntimeException("Question not found with id " + id));
    }

    public void deleteQuestion(Long id) {
        questionRepository.deleteById(id);
    }

}
