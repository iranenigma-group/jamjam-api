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
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@Entity
@Table(name = "video")
public class Video {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 60)
    private String title;

    private Boolean isMovie = false;

    @Column(length = 3000)
    private String summary;

    @Column(length = 100)
    private String language = "فارسی";

    private String imdbLink;
    private String imdbScore;
    private Integer date;
    private Integer audienceAge = 13;
    private String score = "1";

    @Column(length = 80)
    private String org;

    @Column(length = 60)
    private String country = "ایران";

    private Integer duration = 0;
    private Integer views = 0;

    private String poster;
    private String posterMobile;
    private String trailer;

    @CreationTimestamp
    @Column(name = "broadcast_date", nullable = false, columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private LocalDateTime broadcastDate;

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

    /* ===================== Associations ===================== */

    // ✅ Likes: child rows should be deleted when Video is deleted
    @JsonIgnore
    @OneToMany(mappedBy = "video",
            cascade = CascadeType.ALL,
            orphanRemoval = true)
    private List<Like> likes = new ArrayList<>();

    // ✅ Many-to-many: PERSIST/MERGE is fine; DO NOT cascade REMOVE (would delete shared People/Genres)
    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinTable(
            name = "video_actor",
            joinColumns = @JoinColumn(name = "video_id"),
            inverseJoinColumns = @JoinColumn(name = "person_id")
    )
    private List<Person> actors;

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinTable(
            name = "video_category",
            joinColumns = @JoinColumn(name = "video_id"),
            inverseJoinColumns = @JoinColumn(name = "genre_id")
    )
    private List<Genre> category;

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinTable(
            name = "video_director",
            joinColumns = @JoinColumn(name = "video_id"),
            inverseJoinColumns = @JoinColumn(name = "person_id")
    )
    private List<Person> director;

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinTable(
            name = "video_host",
            joinColumns = @JoinColumn(name = "video_id"),
            inverseJoinColumns = @JoinColumn(name = "person_id")
    )
    private List<Person> host;

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinTable(
            name = "video_producer",
            joinColumns = @JoinColumn(name = "video_id"),
            inverseJoinColumns = @JoinColumn(name = "person_id")
    )
    private List<Person> producer;

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinTable(
            name = "video_writer",
            joinColumns = @JoinColumn(name = "video_id"),
            inverseJoinColumns = @JoinColumn(name = "person_id")
    )
    private List<Person> writer;

    // Shared lookups – no REMOVE cascade
    @ManyToOne
    @JoinColumn(name = "type_id")
    private MediaType type;

    @ManyToOne
    @JoinColumn(name = "serial_quiz_id", nullable = true)
    private SerializedQuiz serialQuiz;

    @ManyToOne
    @JoinColumn(name = "single_quiz_id", nullable = true)
    private Quiz singleQuiz;

    @JsonIgnore
    @OneToMany(mappedBy = "notLive", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<LiveIndex> liveIndexes = new ArrayList<>();

    // add this
    @JsonIgnore
    @OneToMany(
            mappedBy = "video",
            cascade = {CascadeType.PERSIST, CascadeType.MERGE}, // no REMOVE here
            orphanRemoval = false
    )
    private List<ir.jjiitv.jamjam.entities.Object> objects;
    /* ===================== Computed URLs ===================== */

    @JsonGetter("posterUrl")
    public String getFullPoster() {
        return AwsConfig.awsUrl + this.poster;
    }

    @JsonGetter("posterMobileUrl")
    public String getFullFilePosterMobile() {
        return AwsConfig.awsUrl + this.posterMobile;
    }

    @JsonGetter("trailerUrl")
    public String getFullFileTrailerUrl() {
        return AwsConfig.awsUrl + this.trailer;
    }
}
