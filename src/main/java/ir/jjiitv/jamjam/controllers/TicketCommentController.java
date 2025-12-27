package ir.jjiitv.jamjam.controllers;

import ir.jjiitv.jamjam.dto.TicketCommentCreateDTO;
import ir.jjiitv.jamjam.dto.TicketCommentResponseDTO;
import ir.jjiitv.jamjam.entities.User;
import ir.jjiitv.jamjam.services.TicketCommentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth/tickets/{ticketId}/comments")
public class TicketCommentController {

    private final TicketCommentService ticketCommentService;

    public TicketCommentController(TicketCommentService ticketCommentService) {
        this.ticketCommentService = ticketCommentService;
    }

    // POST /api/tickets/{ticketId}/comments/add/ - Create a comment for a ticket.
    @PostMapping("/add")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<TicketCommentResponseDTO> createTicketComment(@PathVariable Long ticketId,
                                                                        @Valid @RequestBody TicketCommentCreateDTO dto,
                                                                        Authentication authentication) {
        User user = (User) authentication.getPrincipal();
        TicketCommentResponseDTO responseDTO = ticketCommentService.createTicketComment(user, ticketId, dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
    }
}
