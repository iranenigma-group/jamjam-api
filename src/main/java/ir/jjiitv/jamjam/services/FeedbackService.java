package ir.jjiitv.jamjam.services;

import ir.jjiitv.jamjam.dto.FeedbackCreateDTO;
import ir.jjiitv.jamjam.entities.Feedback;
import ir.jjiitv.jamjam.entities.Object;
import ir.jjiitv.jamjam.repositories.FeedbackRepository;
import ir.jjiitv.jamjam.repositories.ObjectRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

@Service
public class FeedbackService {

    private final FeedbackRepository feedbackRepository;
    private final ObjectRepository myObjectRepository;

    public FeedbackService(FeedbackRepository feedbackRepository, ObjectRepository myObjectRepository) {
        this.feedbackRepository = feedbackRepository;
        this.myObjectRepository = myObjectRepository;
    }

    public Feedback createFeedback(FeedbackCreateDTO dto) {
        Object program = myObjectRepository.findById(dto.getProgramId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Program not found"));
        Feedback feedback = new Feedback();
        feedback.setRate(dto.getRate());
        feedback.setObject(program);
        return feedbackRepository.save(feedback);
    }

    public Page<Feedback> getAllFeedbacks(Pageable pageable, String search) {
        if (search == null || search.trim().isEmpty()) {
            return feedbackRepository.findAll(pageable);
        } else {
            return feedbackRepository.findByObject_TitleContainingIgnoreCase(search, pageable);
        }
    }

    public Optional<Feedback> getFeedbackById(Long id) {
        return feedbackRepository.findById(id);
    }
}
