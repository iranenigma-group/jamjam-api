package ir.jjiitv.jamjam.entities;


import com.fasterxml.jackson.annotation.JsonGetter;
import ir.jjiitv.jamjam.config.AwsConfig;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "ad")
@NoArgsConstructor
public class Ad {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String adStart; // Store file path instead of FileField
    private String adEnd;

    @Column(nullable = false, columnDefinition = "integer default 0")
    private int count;

    //tip : used to be link_id
    @ManyToOne
    @JoinColumn(name = "object_id", nullable = false)
    private Object object; // Assuming ContentObject is another entity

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

    @JsonGetter("adStartUrl")
    public String getFullAdStart() {
        // AwsConfig.awsUrl is populated from application.properties.
        return AwsConfig.awsUrl + this.adStart;
    }
    @JsonGetter("adEndUrl")
    public String getFullAdEnd() {
        // AwsConfig.awsUrl is populated from application.properties.
        return AwsConfig.awsUrl + this.adEnd;
    }

}
