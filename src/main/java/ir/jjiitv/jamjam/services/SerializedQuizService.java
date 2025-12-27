package ir.jjiitv.jamjam.services;

import ir.jjiitv.jamjam.dto.QuizResponseDTO;
import ir.jjiitv.jamjam.dto.SerializedQuizResponseDTO;
import ir.jjiitv.jamjam.entities.Quiz;
import ir.jjiitv.jamjam.entities.SerializedQuiz;
import ir.jjiitv.jamjam.repositories.SerializedQuizRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class SerializedQuizService {
    @Autowired
    private  SerializedQuizRepository serializedQuizRepository;


    public List<SerializedQuizResponseDTO> getAllSerializedQuizzes() {
        List<SerializedQuiz> quizzes = serializedQuizRepository.findAll();
        List<SerializedQuizResponseDTO> result = new ArrayList<>();

        for (SerializedQuiz sq : quizzes) {
            try {
                List<QuizResponseDTO> quizDetails = new ArrayList<>();
                // Iterate over the associated quizzes from the many-to-many field "choice"
                for (Quiz quiz : sq.getChoice()) {
                    QuizResponseDTO qdto = new QuizResponseDTO();
                    qdto.setId(quiz.getId());
                    qdto.setCategory(quiz.getCategory());
                    qdto.setTimer(quiz.getTimer());
                    // Assume videoObject and poster are stored as String paths or URLs.
                    qdto.setVideoObject(quiz.getVideoObject());
                    qdto.setVideoObjectUrl(quiz.getFullVideoObject());
                    qdto.setPoster(quiz.getPoster() != null ? quiz.getPoster() : null);
                    qdto.setPosterUrl(quiz.getFullPoster() != null ? quiz.getFullPoster() : null);
                    quizDetails.add(qdto);
                }
                SerializedQuizResponseDTO dto = new SerializedQuizResponseDTO();
                dto.setId(sq.getId());
                dto.setTitle(sq.getTitle());
                dto.setPoster(sq.getPoster() != null ? sq.getPoster() : null);
                dto.setPosterUrl(sq.getFullPoster() != null ? sq.getFullPoster() : null);
                dto.setQuizzes(quizDetails);
                result.add(dto);
            } catch (Exception e) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid data structure: " + e.getMessage());
            }
        }
        return result;
    }

    public SerializedQuizResponseDTO getSerializedQuizById(Long id) {
        SerializedQuiz sq = serializedQuizRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Serialized quiz not found"));
        try {
            List<QuizResponseDTO> quizDetails = new ArrayList<>();
            for (Quiz quiz : sq.getChoice()) {
                QuizResponseDTO qdto = new QuizResponseDTO();
                qdto.setId(quiz.getId());
                qdto.setCategory(quiz.getCategory());
                qdto.setTimer(quiz.getTimer());
                qdto.setVideoObject(quiz.getVideoObject());
                qdto.setVideoObjectUrl(quiz.getFullVideoObject());
                qdto.setPoster(quiz.getPoster() != null ? quiz.getPoster() : null);
                qdto.setPosterUrl(quiz.getFullPoster() != null ? quiz.getFullPoster() : null);
                quizDetails.add(qdto);
            }
            SerializedQuizResponseDTO dto = new SerializedQuizResponseDTO();
            dto.setId(sq.getId());
            dto.setTitle(sq.getTitle());
            dto.setPoster(sq.getPoster() != null ? sq.getPoster() : null);
            dto.setQuizzes(quizDetails);
            return dto;
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid data structure: " + e.getMessage());
        }
    }

    public Optional<SerializedQuiz> getById(Long id) {
        return serializedQuizRepository.findById(id);
    }



    public Page<SerializedQuiz> getAllSerializedQuizzes(Pageable pageable, String search) {
        if (search == null || search.trim().isEmpty()) {
            return serializedQuizRepository.findAll(pageable);
        } else {
            return serializedQuizRepository.findByTitleContainingIgnoreCase(search, pageable);
        }
    }

    public SerializedQuiz createSerializedQuiz(SerializedQuiz serializedQuiz) {
        return serializedQuizRepository.save(serializedQuiz);
    }

    public SerializedQuiz updateSerializedQuiz(Long id, SerializedQuiz serializedQuizDetails) {
        return serializedQuizRepository.findById(id)
                .map(serializedQuiz -> {
                    serializedQuiz.setTitle(serializedQuizDetails.getTitle());
                    serializedQuiz.setPoster(serializedQuizDetails.getPoster());
                    serializedQuiz.setChoice(serializedQuizDetails.getChoice());
                    return serializedQuizRepository.save(serializedQuiz);
                }).orElseThrow(() -> new RuntimeException("SerializedQuiz not found with id " + id));
    }

    public void deleteSerializedQuiz(Long id) {
        serializedQuizRepository.deleteById(id);
    }

}
