package ir.jjiitv.jamjam.services;


import ir.jjiitv.jamjam.entities.FileRecord;
import ir.jjiitv.jamjam.repositories.FileRecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.Optional;


@Service
public class FileManagerService {

    private final S3Service s3Service;
    private final FileRecordRepository fileRecordRepository;

    @Autowired
    public FileManagerService(S3Service s3Service, FileRecordRepository fileRecordRepository) {
        this.s3Service = s3Service;
        this.fileRecordRepository = fileRecordRepository;
    }

    public FileRecord uploadAndSaveFile(MultipartFile file, String folder) {
        // Use the S3Service to upload the file and get its S3 key.
        String fileKey = s3Service.uploadFile(file, folder);
        if (fileKey != null) {
            // Create a new FileRecord using the file key (relative path) instead of the full URL.
            FileRecord record = new FileRecord(file.getOriginalFilename(), fileKey, folder);
            return fileRecordRepository.save(record);
        }
        throw new RuntimeException("File upload failed");
    }

    public Page<FileRecord> getFileRecords(Pageable pageable, String type, String search) {
        boolean hasSearch = (search != null && !search.trim().isEmpty());
        String term = hasSearch ? search.trim() : null;

        if (type == null || type.isBlank()) {
            return hasSearch
                    ? fileRecordRepository.findByFileNameContainingIgnoreCase(term, pageable)
                    : fileRecordRepository.findAll(pageable);
        }

        switch (type.toLowerCase()) {
            case "video":
                return hasSearch
                        ? fileRecordRepository.findVideosBySearch(term, pageable)
                        : fileRecordRepository.findVideos(pageable);
            case "image":
                return hasSearch
                        ? fileRecordRepository.findImagesBySearch(term, pageable)
                        : fileRecordRepository.findImages(pageable);
            case "subtitle":
                return hasSearch
                        ? fileRecordRepository.findSubtitlesBySearch(term, pageable)
                        : fileRecordRepository.findSubtitles(pageable);
            default:
                return Page.empty(pageable);
        }
    }

    public Optional<FileRecord> getFileRecordById(Long id) {
        return fileRecordRepository.findById(id);
    }

    public void deleteFileRecord(Long id) {
        Optional<FileRecord> optionalRecord = fileRecordRepository.findById(id);
        if (optionalRecord.isPresent()) {
            FileRecord record = optionalRecord.get();
            s3Service.deleteFile(record.getFileUrl());
            fileRecordRepository.delete(record);
        } else {
            throw new RuntimeException("File record not found with id: " + id);
        }
    }
}
