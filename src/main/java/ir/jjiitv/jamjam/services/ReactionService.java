package ir.jjiitv.jamjam.services;

import ir.jjiitv.jamjam.entities.DisLike;
import ir.jjiitv.jamjam.entities.Like;
import ir.jjiitv.jamjam.entities.User;
import ir.jjiitv.jamjam.entities.Video;
import ir.jjiitv.jamjam.repositories.DisLikeRepository;
import ir.jjiitv.jamjam.repositories.LikeRepository;
import ir.jjiitv.jamjam.repositories.VideoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;
import java.util.List;

@Service
public class ReactionService {

    private final LikeRepository likeRepository;
    private final DisLikeRepository disLikeRepository;
    private final VideoRepository videoRepository;

    public ReactionService(LikeRepository likeRepository, DisLikeRepository disLikeRepository, VideoRepository videoRepository) {
        this.likeRepository = likeRepository;
        this.disLikeRepository = disLikeRepository;
        this.videoRepository = videoRepository;
    }

    public String toggleLike(User user, Long videoId) {
        Optional<Video> videoOpt = videoRepository.findById(videoId);
        if (videoOpt.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Video not found.");
        }
        Video video = videoOpt.get();

        Optional<Like> optionalLike = likeRepository.findByUserAndVideo(user, video);
        if (optionalLike.isEmpty()) {
            Like newLike = new Like();
            newLike.setUser(user);
            newLike.setVideo(video);
            likeRepository.save(newLike);
            return "You liked this video.";
        } else {
            likeRepository.delete(optionalLike.get());
            return "You removed your like for this video.";
        }
    }

    public String toggleDislike(User user, Long videoId) {
        Optional<Video> videoOpt = videoRepository.findById(videoId);
        if (videoOpt.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Video not found.");
        }
        Video video = videoOpt.get();

        Optional<DisLike> optionalDislike = disLikeRepository.findByUserAndVideo(user, video);
        if (optionalDislike.isEmpty()) {
            DisLike newDislike = new DisLike();
            newDislike.setUser(user);
            newDislike.setVideo(video);
            disLikeRepository.save(newDislike);
            return "You disliked this video.";
        } else {
            disLikeRepository.delete(optionalDislike.get());
            return "You removed your dislike for this video.";
        }
    }


    public List<Like> getLikesByUser(User user) {
        // Use findByUserWithVideo if you want the video to be eagerly loaded.
        return likeRepository.findByUserWithVideo(user);
    }
}
