package ir.jjiitv.jamjam.dto;

import ir.jjiitv.jamjam.entities.*;
import ir.jjiitv.jamjam.entities.Object;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
public class VideoResponseDTO {
    private Long id;
    private String title;
    private Integer date;
    private String summary;
    private Boolean isMovie;
    private String voteAverage;
    private List<Genre> genres;
    private String country;
    private String originalLanguage;
    private String backdropPath;
    private String backdropPathUrl;
    private String trailer;
    private String trailerUrl;
    private Integer views;
    private List<Person> director;
    private List<Person> actors;
    private List<Person> producer;
    private List<Person> writer;
    private Integer audienceAge;
    private String imdbLink;
    private String imdbScore; // Raw score (imdbScore or score)
    private Quiz singleQuiz;
    private List<Person> host;
    private List<Object> connectedObjects;
    private List<Video> relatedVideos;

    public static VideoResponseDTO fromEntity(Video video,
                                              List<Object> connectedObjects,
                                              List<Video> relatedVideos) {
        VideoResponseDTO dto = new VideoResponseDTO();
        dto.setId(video.getId());
        dto.setIsMovie(video.getIsMovie());

        // Determine raw score from imdbScore or score fields.
        String rawScore = (video.getImdbScore() != null && !video.getImdbScore().isEmpty())
                ? video.getImdbScore() : video.getScore();

        dto.setDate(video.getDate());
        dto.setGenres(video.getCategory());
        dto.setTitle(video.getTitle());
        dto.setSummary(video.getSummary());
        dto.setCountry(video.getCountry());
        dto.setOriginalLanguage(video.getLanguage());
        dto.setBackdropPath(video.getPoster());
        dto.setBackdropPathUrl(video.getFullPoster());
        dto.setTrailer(video.getTrailer() != null ? video.getTrailer() : "");
        dto.setTrailerUrl(video.getFullFileTrailerUrl() != null ? video.getFullFileTrailerUrl() : "");
        dto.setViews(video.getViews());
        dto.setDirector(video.getDirector());
        dto.setActors(video.getActors());
        dto.setProducer(video.getProducer());
        dto.setWriter(video.getWriter());
        dto.setAudienceAge(video.getAudienceAge());
        dto.setImdbLink(video.getImdbLink());
        dto.setImdbScore(rawScore);
        dto.setRelatedVideos(relatedVideos);
        dto.setSingleQuiz(video.getSingleQuiz());
        dto.setHost(video.getHost());
        dto.setConnectedObjects(connectedObjects);
        return dto;
    }
}
