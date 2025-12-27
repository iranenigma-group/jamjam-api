package ir.jjiitv.jamjam.entities;

import com.fasterxml.jackson.annotation.JsonGetter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import ir.jjiitv.jamjam.config.AwsConfig;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@Table(name = "live_index")
public class LiveIndex {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 30, nullable = false)
    private String title;

    // File path or URL for the poster image
    private String poster;

    // File path or URL for the mobile poster image
    private String posterMobile;

    // Timer field for the start time (e.g., 2024-04-09 22:06:32)
    private LocalDateTime timer;

    private boolean repeatable = false;

    // URL field to store a link
    private String link;

    // Live time in minutes for how long this instance remains "live"
    @Column(nullable = false)
    private int liveTime = 0;

    // Comma-separated days of week for repeating (e.g., "Monday,Wednesday")
    @Column(length = 127)
    private String daysOfWeek = "";

    // Foreign key to a Video entity (formerly "not_live" referring to a content video)
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "video_id", nullable = false)   // ✅ only ONE @JoinColumn
    private Video notLive;


    @OneToMany(mappedBy = "live", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<Image> images;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false, columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false, columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private LocalDateTime updatedAt;

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    @JsonGetter("posterUrl")
    public String getFullPoster() {
        // AwsConfig.awsUrl is populated from application.properties.
        return AwsConfig.awsUrl + this.poster;
    }

    @JsonGetter("posterMobileUrl")
    public String getFullFilePosterMobile() {
        // AwsConfig.awsUrl is populated from application.properties.
        return AwsConfig.awsUrl + this.posterMobile;
    }
}
