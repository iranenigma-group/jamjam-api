package ir.jjiitv.jamjam.controllers.admin;

import ir.jjiitv.jamjam.dto.TicketCommentCreateAdminDto;
import ir.jjiitv.jamjam.entities.TicketComment;
import ir.jjiitv.jamjam.entities.Ticket;
import ir.jjiitv.jamjam.entities.Admin;
import ir.jjiitv.jamjam.services.TicketCommentService;
import ir.jjiitv.jamjam.services.TicketService;
import jakarta.validation.Valid;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.security.core.Authentication;

@RestController
@RequestMapping("/admin/ticket/comments")
public class TicketCommentAdminController {
    @Autowired
    private TicketCommentService ticketCommentService;

    @Autowired
    private TicketService ticketService;


    @GetMapping
    public ResponseEntity<Page<TicketComment>> getAllTicketComments(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String search,
            @RequestParam(required = false, name = "ticket_id") Long ticketId) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        Page<TicketComment> comments = ticketCommentService.getAllTicketComments(pageable, search, ticketId);
        return ResponseEntity.ok(comments);
    }


    @PostMapping
    public ResponseEntity<TicketComment> createTicketComment(@RequestBody @Valid TicketCommentCreateAdminDto createDto, Authentication authentication) {
        TicketComment ticketComment = new TicketComment();
        // Copy simple properties from the DTO (ignoring adminId and userId as we'll override them)
        BeanUtils.copyProperties(createDto, ticketComment);
        // Load the associated Ticket entity based on ticketId from the DTO
        Ticket ticket = ticketService.getTicketById(createDto.getTicketId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Ticket not found with id " + createDto.getTicketId()));
        ticketComment.setTicket(ticket);

        ticketComment.setUser(ticket.getUser());

        Admin loggedInAdmin = (Admin) authentication.getPrincipal();
        ticketComment.setAdmin(loggedInAdmin);

        TicketComment createdComment = ticketCommentService.createTicketAdminComment(ticketComment);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdComment);
    }
}
