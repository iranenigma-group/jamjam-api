package ir.jjiitv.jamjam.controllers;

import ir.jjiitv.jamjam.dto.TicketAllResponseDTO;
import ir.jjiitv.jamjam.dto.TicketCreateDTO;
import ir.jjiitv.jamjam.dto.TicketResponseDTO;
import ir.jjiitv.jamjam.entities.User;
import ir.jjiitv.jamjam.services.TicketService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/auth/tickets")
public class TicketController {

    private final TicketService ticketService;

    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    // POST /api/tickets/create/ - Create a new ticket.
    @PostMapping("/create")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<TicketResponseDTO> createTicket(@Valid @RequestBody TicketCreateDTO dto,
                                                          Authentication authentication) {
        User user = (User) authentication.getPrincipal();
        TicketResponseDTO responseDTO = ticketService.createTicket(user, dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
    }

    // GET /api/tickets/ - List tickets for the authenticated user.
    @GetMapping("")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<List<TicketAllResponseDTO>> listTickets(Authentication authentication) {
        User user = (User) authentication.getPrincipal();
        List<TicketAllResponseDTO> dtos = ticketService.getTicketsForUser(user);
        return ResponseEntity.ok(dtos);
    }

    // GET /api/tickets/{id}/ - Get details of a specific ticket including its comments.
    @GetMapping("/{id}")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<TicketResponseDTO> ticketDetail(@PathVariable Long id, Authentication authentication) {
        User user = (User) authentication.getPrincipal();
        TicketResponseDTO dto = ticketService.getTicketDetail(user, id);
        return ResponseEntity.ok(dto);
    }
}
