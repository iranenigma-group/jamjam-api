package ir.jjiitv.jamjam.services;

import ir.jjiitv.jamjam.dto.TicketCommentCreateDTO;
import ir.jjiitv.jamjam.dto.TicketCommentResponseDTO;
import ir.jjiitv.jamjam.entities.Ticket;
import ir.jjiitv.jamjam.entities.TicketComment;
import ir.jjiitv.jamjam.entities.User;
import ir.jjiitv.jamjam.repositories.TicketCommentRepository;
import ir.jjiitv.jamjam.repositories.TicketRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class TicketCommentService {

    private final TicketCommentRepository ticketCommentRepository;
    private final TicketRepository ticketRepository;

    public TicketCommentService(TicketCommentRepository ticketCommentRepository, TicketRepository ticketRepository) {
        this.ticketCommentRepository = ticketCommentRepository;
        this.ticketRepository = ticketRepository;
    }

    public TicketCommentResponseDTO createTicketComment(User user, Long ticketId, TicketCommentCreateDTO dto) {
        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Ticket does not exist"));
        TicketComment comment = new TicketComment();
        comment.setText(dto.getText());
        comment.setTicket(ticket);
        comment.setUser(user);
        TicketComment savedComment = ticketCommentRepository.save(comment);
        return TicketCommentResponseDTO.fromEntity(savedComment);
    }


    public Page<TicketComment> getAllTicketComments(Pageable pageable, String search, Long ticketId) {
        if (ticketId != null) {
            if (search != null && !search.trim().isEmpty()) {
                return ticketCommentRepository.findByTicket_IdAndTextContainingIgnoreCase(ticketId, search, pageable);
            } else {
                return ticketCommentRepository.findByTicket_Id(ticketId, pageable);
            }
        } else {
            if (search != null && !search.trim().isEmpty()) {
                return ticketCommentRepository.findByTextContainingIgnoreCase(search, pageable);
            } else {
                return ticketCommentRepository.findAll(pageable);
            }
        }
    }

    public TicketComment createTicketAdminComment(TicketComment ticketComment) {
        return ticketCommentRepository.save(ticketComment);
    }
}
