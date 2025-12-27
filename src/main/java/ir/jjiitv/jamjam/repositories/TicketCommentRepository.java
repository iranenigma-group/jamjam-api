package ir.jjiitv.jamjam.repositories;

import ir.jjiitv.jamjam.entities.Ticket;
import ir.jjiitv.jamjam.entities.TicketComment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TicketCommentRepository extends JpaRepository<TicketComment, Long> {
    List<TicketComment> findByTicket(Ticket ticket);
    Page<TicketComment> findByTextContainingIgnoreCase(String text, Pageable pageable);
    Page<TicketComment> findByTicket_Id(Long ticketId, Pageable pageable);
    Page<TicketComment> findByTicket_IdAndTextContainingIgnoreCase(Long ticketId, String text, Pageable pageable);

}
