package ir.jjiitv.jamjam.repositories;

import ir.jjiitv.jamjam.entities.Ticket;
import ir.jjiitv.jamjam.entities.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TicketRepository extends JpaRepository<Ticket, Long> {
    List<Ticket> findByUser(User user);
    Optional<Ticket> findByIdAndUser(Long id, User user);

    Page<Ticket> findByTicketIdContainingIgnoreCaseOrTitleContainingIgnoreCase(String ticketId, String title, Pageable pageable);
}
