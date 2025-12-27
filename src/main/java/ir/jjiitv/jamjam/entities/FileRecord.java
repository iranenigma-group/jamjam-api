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
@Table(name = "file_records")
@Data
@NoArgsConstructor
public class FileRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fileName;

    private String fileUrl;

    private String folder;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false,
            columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false,
            columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private LocalDateTime updatedAt;

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    // Custom constructor to create a new FileRecord with required fields
    public FileRecord(String fileName, String fileUrl, String folder) {
        this.fileName = fileName;
        this.fileUrl = fileUrl;
        this.folder = folder;
    }

    @JsonGetter("fileAddressUrl")
    public String getFullFileUrl() {
        // AwsConfig.awsUrl is populated from application.properties.
        return AwsConfig.awsUrl + this.fileUrl;
    }


}
