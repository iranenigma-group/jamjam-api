package ir.jjiitv.jamjam.controllers.admin;

import ir.jjiitv.jamjam.dto.TicketCreateAdminDto;
import ir.jjiitv.jamjam.entities.Admin;
import ir.jjiitv.jamjam.entities.Ticket;
import ir.jjiitv.jamjam.entities.User;
import ir.jjiitv.jamjam.entities.Video;
import ir.jjiitv.jamjam.services.AdminService;
import ir.jjiitv.jamjam.services.TicketService;
import ir.jjiitv.jamjam.services.UserService;
import ir.jjiitv.jamjam.services.VideoService;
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

@RestController
@RequestMapping("/admin/tickets")
public class TicketAdminController {
    @Autowired
    private TicketService ticketService;

    @Autowired
    private VideoService videoService;

    @Autowired
    private UserService userService;

    @Autowired
    private AdminService adminService;

    // GET: Retrieve a paginated list of Tickets sorted by descending createdAt with an optional search parameter
    @GetMapping
    public ResponseEntity<Page<Ticket>> getAllTickets(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String search) {
        // Sort by createdAt (descending)
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        Page<Ticket> tickets = ticketService.getAllTickets(pageable, search);
        return ResponseEntity.ok(tickets);
    }

    // GET: Retrieve a single Ticket by id
    @GetMapping("/{id}")
    public ResponseEntity<Ticket> getTicketById(@PathVariable Long id) {
        return ticketService.getTicketById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST: Create a new Ticket using TicketCreateDto (request DTO only)
    @PostMapping
    public ResponseEntity<Ticket> createTicket(@RequestBody @Valid TicketCreateAdminDto createDto) {
        Ticket ticket = new Ticket();
        BeanUtils.copyProperties(createDto, ticket);

        // Load and set the related Video (program)
        Video program = videoService.getVideoById(createDto.getProgramId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Video not found with id " + createDto.getProgramId()));
        ticket.setProgram(program);

        // Load and set the ticket owner (User)
        User owner = userService.getUserById(createDto.getUserId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "User not found with id " + createDto.getUserId()));
        ticket.setUser(owner);

        // Load and set the staff that resolved the ticket, if provided
        if (createDto.getResolvedById() != null) {
            Admin resolver = adminService.getAdminById(createDto.getResolvedById())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Admin not found with id " + createDto.getResolvedById()));
            ticket.setResolvedBy(resolver);
        }

        Ticket createdTicket = ticketService.createTicket(ticket);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdTicket);
    }

    // PUT: Update an existing Ticket using TicketUpdateDto (request DTO only)
    @PutMapping("/{id}")
    public ResponseEntity<Ticket> updateTicket(@PathVariable Long id, @RequestBody @Valid TicketCreateAdminDto updateDto) {
        Ticket existingTicket = ticketService.getTicketById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Ticket not found with id " + id));
        BeanUtils.copyProperties(updateDto, existingTicket);

        // Update the related Video (program)
        Video program = videoService.getVideoById(updateDto.getProgramId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Video not found with id " + updateDto.getProgramId()));
        existingTicket.setProgram(program);

        // Update the ticket owner (User)
        User owner = userService.getUserById(updateDto.getUserId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "User not found with id " + updateDto.getUserId()));
        existingTicket.setUser(owner);

        // Update the resolver (staff) if provided
        if (updateDto.getResolvedById() != null) {
            Admin resolver = adminService.getAdminById(updateDto.getResolvedById())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Admin not found with id " + updateDto.getResolvedById()));
            existingTicket.setResolvedBy(resolver);
        } else {
            existingTicket.setResolvedBy(null);
        }

        // Optionally, update the resolvedDate if needed
        // (assuming updateDto may include a resolvedDate if you add that field; otherwise, it remains unchanged)

        Ticket updatedTicket = ticketService.updateTicket(id, existingTicket);
        return ResponseEntity.ok(updatedTicket);
    }

    // DELETE: Delete a Ticket by id
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTicket(@PathVariable Long id) {
        ticketService.deleteTicket(id);
        return ResponseEntity.noContent().build();
    }

}
