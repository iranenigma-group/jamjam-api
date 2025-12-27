package ir.jjiitv.jamjam.services;

import ir.jjiitv.jamjam.dto.TicketAllResponseDTO;
import ir.jjiitv.jamjam.dto.TicketCreateDTO;
import ir.jjiitv.jamjam.dto.TicketResponseDTO;
import ir.jjiitv.jamjam.dto.TicketCommentResponseDTO;
import ir.jjiitv.jamjam.entities.Ticket;
import ir.jjiitv.jamjam.entities.User;
import ir.jjiitv.jamjam.entities.Video;
import ir.jjiitv.jamjam.repositories.TicketRepository;
import ir.jjiitv.jamjam.repositories.VideoRepository;
import ir.jjiitv.jamjam.repositories.TicketCommentRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class TicketService {

    private final TicketRepository ticketRepository;
    private final VideoRepository videoRepository;
    private final TicketCommentRepository ticketCommentRepository;

    public TicketService(TicketRepository ticketRepository, VideoRepository videoRepository,
                         TicketCommentRepository ticketCommentRepository) {
        this.ticketRepository = ticketRepository;
        this.videoRepository = videoRepository;
        this.ticketCommentRepository = ticketCommentRepository;
    }

    public TicketResponseDTO createTicket(User user, TicketCreateDTO dto) {
        // Retrieve the associated video (program)
        Video video = videoRepository.findById(dto.getProgramId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Video not found"));
        Ticket ticket = new Ticket();
        ticket.setTitle(dto.getTitle());
        ticket.setIssueDescription(dto.getIssueDescription());
        ticket.setProgram(video);
        ticket.setUser(user);
        ticket.setCompletedStatus(false);
        Ticket savedTicket = ticketRepository.save(ticket);
        // For creation, there are no comments yet.
        return TicketResponseDTO.fromEntity(savedTicket, null);
    }

    public List<TicketAllResponseDTO> getTicketsForUser(User user) {
        List<Ticket> tickets = ticketRepository.findByUser(user);
        return tickets.stream().map(TicketAllResponseDTO::fromEntity).collect(Collectors.toList());
    }

    public TicketResponseDTO getTicketDetail(User user, Long id) {
        Ticket ticket = ticketRepository.findByIdAndUser(id, user)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Ticket not found"));
        List<TicketCommentResponseDTO> commentDTOs = ticketCommentRepository.findByTicket(ticket)
                .stream()
                .map(ir.jjiitv.jamjam.dto.TicketCommentResponseDTO::fromEntity)
                .collect(Collectors.toList());
        return TicketResponseDTO.fromEntity(ticket, commentDTOs);
    }


    //admin:

    public Page<Ticket> getAllTickets(Pageable pageable, String search) {
        if (search == null || search.trim().isEmpty()) {
            return ticketRepository.findAll(pageable);
        } else {
            return ticketRepository.findByTicketIdContainingIgnoreCaseOrTitleContainingIgnoreCase(search, search, pageable);
        }
    }

    public Optional<Ticket> getTicketById(Long id) {
        return ticketRepository.findById(id);
    }

    public Ticket createTicket(Ticket ticket) {
        return ticketRepository.save(ticket);
    }

    public Ticket updateTicket(Long id, Ticket ticketDetails) {
        return ticketRepository.findById(id)
                .map(ticket -> {
                    ticket.setTitle(ticketDetails.getTitle());
                    ticket.setIssueDescription(ticketDetails.getIssueDescription());
                    ticket.setCompletedStatus(ticketDetails.getCompletedStatus());
                    ticket.setProgram(ticketDetails.getProgram());
                    ticket.setUser(ticketDetails.getUser());
                    ticket.setResolvedBy(ticketDetails.getResolvedBy());
                    ticket.setResolvedDate(ticketDetails.getResolvedDate());
                    // Do not update ticketId or createdDate (if managed by DB or system)
                    return ticketRepository.save(ticket);
                }).orElseThrow(() -> new RuntimeException("Ticket not found with id " + id));
    }

    public void deleteTicket(Long id) {
        ticketRepository.deleteById(id);
    }

}
