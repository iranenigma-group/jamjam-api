package ir.jjiitv.jamjam.entities;

import com.fasterxml.jackson.annotation.JsonGetter;
import ir.jjiitv.jamjam.config.AwsConfig;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.Set;

@Data
@NoArgsConstructor
@Entity
@Table(name = "serialized_quiz")
public class SerializedQuiz {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Default empty string.
    @Column(length = 250, nullable = false)
    private String title = "";

    // Poster field: store file path or URL.
    private String poster;

    // Many-to-Many relationship with Quiz.
    @ManyToMany
    @JoinTable(
            name = "serialized_quiz_quiz",
            joinColumns = @JoinColumn(name = "serialized_quiz_id"),
            inverseJoinColumns = @JoinColumn(name = "quiz_id")
    )
    private Set<Quiz> choice;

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

    @JsonGetter("posterUrl")
    public String getFullPoster() {
        return AwsConfig.awsUrl + this.poster;
    }

}
