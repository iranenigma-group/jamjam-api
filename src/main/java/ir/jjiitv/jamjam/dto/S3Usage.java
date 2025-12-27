package ir.jjiitv.jamjam.dto;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class S3Usage {
    private long usedSize;       // in bytes
//    private long totalCapacity;  // in bytes; can be zero or a configured value
}