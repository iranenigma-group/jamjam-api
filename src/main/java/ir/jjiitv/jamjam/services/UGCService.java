package ir.jjiitv.jamjam.services;

import ir.jjiitv.jamjam.dto.UGCCreateDTO;
import ir.jjiitv.jamjam.entities.UGC;
import ir.jjiitv.jamjam.entities.User;
import ir.jjiitv.jamjam.entities.Video;
import ir.jjiitv.jamjam.repositories.UGCRepository;
import ir.jjiitv.jamjam.repositories.VideoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

@Service
public class UGCService {

    @Autowired
    private S3Service s3Service;
    @Autowired
    private UGCRepository ugcRepository;
    @Autowired
    private VideoRepository videoRepository;

    // Allowed content types for file uploads.
    private static final Set<String> ALLOWED_FILE_TYPES = new HashSet<>(Arrays.asList(
            "video/mp4", "video/mpeg", "video/quicktime",
            "video/x-msvideo", "video/x-ms-wmv",
            "image/jpeg", "image/png", "image/gif",
            "image/webp", "image/bmp", "image/tiff"
    ));
    // Maximum file size: 1GB
    private static final long MAX_FILE_SIZE = 1L * 1024 * 1024 * 1024;

    public UGCService(UGCRepository ugcRepository, VideoRepository videoRepository) {
        this.ugcRepository = ugcRepository;
        this.videoRepository = videoRepository;
    }

    public UGC createUGC(User user, UGCCreateDTO dto, MultipartFile file) {
        // Validate file size.
        if (file.getSize() > MAX_FILE_SIZE) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "File size exceeds the maximum limit of 1GB.");
        }
        // Validate content type.
        if (!ALLOWED_FILE_TYPES.contains(file.getContentType())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Unsupported file type. Allowed formats: MP4, MPEG, QuickTime, AVI, WMV, JPEG, PNG, GIF, WEBP, BMP, TIFF.");
        }
        // Optionally log file information.
        System.out.println("File info: " + file.getOriginalFilename());

        // Retrieve the associated video.
        Video video = videoRepository.findById(dto.getVideoId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "ویديو یافت نشد"));

        // Upload the file to S3 in the "ugc" folder and get its relative file key.
        String folder = "ugc";
        String fileKey = s3Service.uploadFile(file, folder);

        // Create and populate the UGC entity.
        UGC ugc = new UGC();
        ugc.setUser(user);
        ugc.setTitle(dto.getTitle());
        ugc.setVideo(video);
        ugc.setFile(fileKey);

        return ugcRepository.save(ugc);
    }

    public Page<UGC> getAllUGCs(Pageable pageable, String search) {
        if (search == null || search.trim().isEmpty()) {
            return ugcRepository.findAll(pageable);
        } else {
            return ugcRepository.findByTitleContainingIgnoreCaseOrVideo_TitleContainingIgnoreCaseOrUser_UsernameContainingIgnoreCaseOrUser_FirstNameContainingIgnoreCaseOrUser_LastNameContainingIgnoreCase(
                    search, search, search, search, search, pageable);
        }
    }

    public Optional<UGC> getUGCById(Long id) {
        return ugcRepository.findById(id);
    }
}
