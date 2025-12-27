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
@Table(name = "midroll")
public class Midroll {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 255)
    private String title;

    // Stores the timestamp input as entered (e.g. "M:SS")
    @Column(name = "timestamp_input", length = 10)
    private String timestampInput;

    // Stores the timestamp in seconds; non-editable via UI
    @Column(name = "timestamp_seconds")
    private Integer timestampSeconds;

    private String ads;

    // tip : used to be link_id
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

    @JsonGetter("adsUrl")
    public String getFullAds() {
        return AwsConfig.awsUrl + this.ads;
    }
}

