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
@Table(name = "moving_ad")
public class MovingAd {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 255)
    private String title;

    // Long text field for the ad text.
    @Column(columnDefinition = "TEXT")
    private String text;

    // Stores the timestamp input as entered (e.g., "M:SS").
    @Column(name = "timestamp_input", length = 10)
    private String timestampInput;

    // Stores the timestamp in seconds.
    @Column(name = "timestamp_seconds")
    private Integer timestampSeconds;

    //tip : used to be link_id
    @ManyToOne(optional = false)
    @JoinColumn(name = "object_id", nullable = false)
    private Object object;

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
