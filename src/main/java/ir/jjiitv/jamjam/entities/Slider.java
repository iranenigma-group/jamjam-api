package ir.jjiitv.jamjam.entities;

import com.fasterxml.jackson.annotation.JsonGetter;
import ir.jjiitv.jamjam.config.AwsConfig;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@Entity
@Table(name = "slider")
public class Slider {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 50)
    private String title;

    // Poster image file path
    private String poster;

    @Column(length = 600)
    private String summary;

    private String score = "1";

    // Video file path (short video of about 5 seconds)
    private String video;

    @Column(name = "order_number")
    private Integer order = 0;

    //tip : this used to be link_id
    @ManyToOne
    @JoinColumn(name = "video_id")
    private Video link;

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

    @JsonGetter("videoUrl")
    public String getFullVideo() {
        return AwsConfig.awsUrl + this.video;
    }

    @JsonGetter("posterUrl")
    public String getFullPoster() {
        return AwsConfig.awsUrl + this.poster;
    }
}
