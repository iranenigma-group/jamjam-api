package ir.jjiitv.jamjam.services;

import ir.jjiitv.jamjam.entities.Genre;
import ir.jjiitv.jamjam.entities.Video;
import ir.jjiitv.jamjam.repositories.ObjectRepository;
import ir.jjiitv.jamjam.repositories.VideoRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;
import java.time.LocalDateTime;

@Service
public class VideoService {

    @Autowired
    private VideoRepository videoRepository;

    @Autowired
    private ObjectRepository objectRepository;


    public Page<Video> getVideos(Long typeId, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        LocalDateTime now = LocalDateTime.now();

        if (typeId != null) {
            return videoRepository.findByTypeIdAndBroadcastDateLessThanEqual(typeId, now, pageable);
        }
        return videoRepository.findByBroadcastDateLessThanEqual(now, pageable);
    }

    @Transactional
    public Video getVideoDetail(Long id) {
        int updated = videoRepository.incrementViews(id);
        if (updated == 0) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "ویدیو یافت نشد");
        }
        Video video = videoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "ویديو یافت نشد."));

        if (video.getBroadcastDate() == null || video.getBroadcastDate().isAfter(LocalDateTime.now())) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "زمان پخش ویدیو فرا نرسیده است !");
        }
        return video;
    }
    // Dynamically builds a Specification based on query parameters for search
    public Page<Video> searchVideos(String title, Integer type, Double score, Integer date,
                                    String category, Integer audienceAge, String country,
                                    int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return videoRepository.searchVideos(title, type, score, date, category, audienceAge, country,
                LocalDateTime.now(), pageable);
    }


    public List<Video> getRelatedVideos(Video video) {
        List<Genre> categories = video.getCategory();
        if (categories == null || categories.isEmpty()) {
            return List.of(); // return an empty list if there are no categories
        }
        return videoRepository.findDistinctTop5ByCategoryInAndBroadcastDateLessThanEqualAndIdNot(categories, LocalDateTime.now(), video.getId());
    }

    public Page<Video> getAllVideos(Pageable pageable, String search) {
        if (search == null || search.isEmpty()) {
            return videoRepository.findAll(pageable);
        } else {
            return videoRepository.findByTitleContainingIgnoreCaseOrSummaryContainingIgnoreCaseOrLanguageContainingIgnoreCaseOrCountryContainingIgnoreCase(
                    search, search, search, search, pageable);
        }
    }

    public Optional<Video> getVideoById(Long id) {
        return videoRepository.findById(id);
    }

    public Video createVideo(Video video) {
        return videoRepository.save(video);
    }

    public Video updateVideo(Long id, Video videoDetails) {
        return videoRepository.findById(id)
                .map(video -> {
                    video.setTitle(videoDetails.getTitle());
                    video.setIsMovie(videoDetails.getIsMovie());
                    video.setSummary(videoDetails.getSummary());
                    video.setLanguage(videoDetails.getLanguage());
                    video.setImdbLink(videoDetails.getImdbLink());
                    video.setImdbScore(videoDetails.getImdbScore());
                    video.setDate(videoDetails.getDate());
                    video.setAudienceAge(videoDetails.getAudienceAge());
                    video.setScore(videoDetails.getScore());
                    video.setOrg(videoDetails.getOrg());
                    video.setCountry(videoDetails.getCountry());
                    video.setDuration(videoDetails.getDuration());
                    video.setViews(videoDetails.getViews());
                    video.setPoster(videoDetails.getPoster());
                    video.setPosterMobile(videoDetails.getPosterMobile());
                    video.setTrailer(videoDetails.getTrailer());
                    video.setActors(videoDetails.getActors());
                    video.setCategory(videoDetails.getCategory());
                    video.setDirector(videoDetails.getDirector());
                    video.setHost(videoDetails.getHost());
                    video.setProducer(videoDetails.getProducer());
                    video.setWriter(videoDetails.getWriter());
                    video.setType(videoDetails.getType());
                    video.setSerialQuiz(videoDetails.getSerialQuiz());
                    video.setSingleQuiz(videoDetails.getSingleQuiz());
                    return videoRepository.save(video);
                }).orElseThrow(() -> new RuntimeException("Video not found with id " + id));
    }

    @Transactional
    public void deleteVideo(Long id) {
        objectRepository.clearVideoByVideoId(id);

        videoRepository.deleteById(id);
    }
}
