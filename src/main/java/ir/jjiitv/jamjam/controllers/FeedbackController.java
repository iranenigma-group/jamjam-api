package ir.jjiitv.jamjam.controllers;

import ir.jjiitv.jamjam.dto.FeedbackCreateDTO;
import ir.jjiitv.jamjam.entities.Feedback;
import ir.jjiitv.jamjam.services.FeedbackService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class FeedbackController {

    private final FeedbackService feedbackService;

    public FeedbackController(FeedbackService feedbackService) {
        this.feedbackService = feedbackService;
    }

    @PostMapping("/feedback")
    public ResponseEntity<Feedback> createFeedback(@Valid @RequestBody FeedbackCreateDTO dto) {
        Feedback createdFeedback = feedbackService.createFeedback(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdFeedback);
    }
}
