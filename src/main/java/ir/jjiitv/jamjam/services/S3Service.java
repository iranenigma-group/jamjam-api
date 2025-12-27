package ir.jjiitv.jamjam.services;

import com.amazonaws.auth.AWSStaticCredentialsProvider;
import com.amazonaws.auth.BasicAWSCredentials;
import com.amazonaws.client.builder.AwsClientBuilder;
import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.AmazonS3ClientBuilder;
import com.amazonaws.services.s3.model.DeleteObjectRequest;
import com.amazonaws.services.s3.model.PutObjectRequest;
import ir.jjiitv.jamjam.dto.S3Usage;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import com.amazonaws.services.s3.model.ListObjectsV2Request;
import com.amazonaws.services.s3.model.ListObjectsV2Result;
import com.amazonaws.services.s3.model.S3ObjectSummary;
import com.amazonaws.services.s3.model.AmazonS3Exception;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

@Service
public class S3Service {

    private final AmazonS3 s3client;

    @Value("${aws.s3.bucketName}")
    private String bucketName;

    // Using a dummy region if you don't have one.
    private static final String DEFAULT_REGION = "us-east-1";

    public S3Service(@Value("${aws.accessKeyId}") String accessKeyId,
                     @Value("${aws.secretKey}") String secretKey,
                     @Value("${aws.url}") String awsUrl) {
        BasicAWSCredentials awsCreds = new BasicAWSCredentials(accessKeyId, secretKey);
        this.s3client = AmazonS3ClientBuilder.standard()
                .withEndpointConfiguration(
                        new AwsClientBuilder.EndpointConfiguration(awsUrl, DEFAULT_REGION))
                .withCredentials(new AWSStaticCredentialsProvider(awsCreds))
                .withPathStyleAccessEnabled(true)
                .build();
    }

    public String uploadFile(MultipartFile multipartFile, String folder) {
        // Create a unique file key using folder, timestamp, and original file name.
        String fileKey = folder + "/" + System.currentTimeMillis() + "-" + multipartFile.getOriginalFilename();
        try {
            File file = convertMultiPartToFile(multipartFile);
            // Upload file using the file key.
            s3client.putObject(new PutObjectRequest(bucketName, fileKey, file));
            file.delete(); // Optionally delete the temporary file
            // Return only the file key (relative path).
            return fileKey;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // Delete a file from S3 given its file key.

    public void deleteFile(String fileKey) {
        int maxAttempts = 5;
        long backoffMillis = 500L;

        for (int attempt = 1; attempt <= maxAttempts; attempt++) {
            try {
                boolean exists = s3client.doesObjectExist(bucketName, fileKey);
                System.out.println("Attempting to delete file from S3");
                System.out.println("Bucket: " + bucketName);
                System.out.println("File Key: " + fileKey);
                System.out.println("Exists: " + exists);

                if (exists) {
                    s3client.deleteObject(new DeleteObjectRequest(bucketName, fileKey));
                    System.out.println("Delete request sent successfully.");
                } else {
                    System.out.println("File not found on S3: " + fileKey);
                }
                return; // موفق شدیم، از متد خارج شو
            } catch (AmazonS3Exception e) {
                if ("SlowDownWrite".equals(e.getErrorCode()) && attempt < maxAttempts) {
                    System.out.println("S3 SlowDownWrite, retrying... attempt " + attempt);
                    try {
                        Thread.sleep(backoffMillis);
                    } catch (InterruptedException ie) {
                        Thread.currentThread().interrupt();
                        throw new RuntimeException("Interrupted while backing off for S3 delete", ie);
                    }
                    backoffMillis *= 2;
                } else {
                    e.printStackTrace();
                    throw new RuntimeException("Failed to delete file from S3: " + fileKey, e);
                }
            } catch (Exception e) {
                e.printStackTrace();
                throw new RuntimeException("Failed to delete file from S3: " + fileKey, e);
            }
        }

        throw new RuntimeException("Failed to delete file from S3 after retries: " + fileKey);
    }


    private File convertMultiPartToFile(MultipartFile file) throws IOException {
        File convFile = new File(file.getOriginalFilename());
        try (FileOutputStream fos = new FileOutputStream(convFile)) {
            fos.write(file.getBytes());
        }
        return convFile;
    }

    public long getUsedSize() {
        long totalSize = 0;
        String continuationToken = null;
        do {
            ListObjectsV2Request req = new ListObjectsV2Request()
                    .withBucketName(bucketName)
                    .withContinuationToken(continuationToken);
            ListObjectsV2Result result = s3client.listObjectsV2(req);
            for (S3ObjectSummary summary : result.getObjectSummaries()) {
                totalSize += summary.getSize();
            }
            continuationToken = result.getNextContinuationToken();
        } while (continuationToken != null);
        return totalSize;
    }

    // Returns an S3Usage instance with used and total capacity information.
    public S3Usage getS3Usage() {
        long used = getUsedSize();
        return new S3Usage(used);
    }
}
