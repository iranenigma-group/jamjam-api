package ir.jjiitv.jamjam.entities;


import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "cards")
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Cards {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 255)
    private String title;

    @Column(name = "timestamp_input", length = 10, nullable = true)
    private String timestampInput; // Equivalent to timestamp_input

    @Column(name = "timestamp_seconds", nullable = true, updatable = false)
    private Integer timestampSeconds; // Equivalent to timestamp_seconds (non-editable)

    @ManyToOne
    @JoinColumn(name = "object_id", nullable = false)
    private Object object; // Equivalent to ForeignKey (content.Object)


    @ManyToOne
    @JoinColumn(name = "quiz_id", nullable = false)
    private SerializedQuiz quiz; // Equivalent to ForeignKey (quiz.SerializedQuiz)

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
