package ir.jjiitv.jamjam.entities;


import com.fasterxml.jackson.annotation.JsonGetter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import ir.jjiitv.jamjam.config.AwsConfig;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
@Entity
@Data
@NoArgsConstructor
public class Object {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 100, nullable = false)
    private String title;

    @Column(nullable = true)
    private String videoObject;

    @Column(length = 1000, nullable = true)
    private String description;

    @Column(nullable = true)
    private String poster;

    @Column(nullable = false)
    private int count = 0;

    @ManyToOne
    @JoinColumn(name = "season_id", nullable = true)
    private Season season;

    @JsonManagedReference
    @OneToMany(mappedBy = "object", fetch = FetchType.LAZY)
    private List<Subtitle> subtitles;

    @ManyToOne
    @JoinColumn(name = "video_id", nullable = true)  // make it NOT NULL if they must belong
    private Video video;

    @Column(nullable = false)
    private Long watchTime = 0L; // use wrapper Long so Hibernate can set null safely

    @CreationTimestamp
    @Column(name = "broadcast_date", nullable = false,
            columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private LocalDateTime broadcastDate;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false,
            columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false,
            columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private LocalDateTime updatedAt;

    @PrePersist
    public void prePersist() {
        if (watchTime == null) {
            watchTime = 0L;
        }
    }

    @PreUpdate
    public void onUpdate() {
        if (watchTime == null) {
            watchTime = 0L;
        }
        updatedAt = LocalDateTime.now();
    }

    // Safe getter
    public Long getWatchTime() {
        return watchTime == null ? 0L : watchTime;
    }

    public void setWatchTime(Long watchTime) {
        this.watchTime = (watchTime == null ? 0L : watchTime);
    }

    @JsonGetter("posterUrl")
    public String getFullPoster() {
        return AwsConfig.awsUrl + this.poster;
    }

    @JsonGetter("videoObjectUrl")
    public String getFullVideoObject() {
        return AwsConfig.awsUrl + this.videoObject;
    }

    public void addWatchTime(LocalDateTime startTime, LocalDateTime endTime) {
        if (startTime == null || endTime == null) return;
        long seconds = Duration.between(startTime, endTime).getSeconds();
        if (seconds > 0) {
            this.watchTime = getWatchTime() + seconds;
        }
    }
}
