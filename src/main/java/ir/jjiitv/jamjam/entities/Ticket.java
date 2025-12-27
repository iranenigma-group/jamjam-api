package ir.jjiitv.jamjam.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@Entity
@Table(name = "ticket")
public class Ticket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "ticket_id", length = 8, unique = true)
    private String ticketId;

    @Column(length = 50, nullable = false)
    private String title;

    @Column(name = "issue_description", length = 1000, nullable = false)
    private String issueDescription;

    @Column(name = "completed_status", nullable = false)
    private Boolean completedStatus = false;


    @Column(name = "resolved_date")
    private LocalDateTime resolvedDate;

    // Foreign key to Video (program field)
    // Assuming you have a Video entity in your content module.
    @ManyToOne(optional = false)
    @JoinColumn(name = "program_id", nullable = false)
    private Video program;

    // Foreign key to User for the staff member who resolved the ticket (nullable)
    @ManyToOne
    @JoinColumn(name = "resolved_by")
    private Admin resolvedBy;

    // Foreign key to User for the ticket owner
    @ManyToOne(optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false , columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false , columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private LocalDateTime updatedAt;

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
