package ir.jjiitv.jamjam.services;

import ir.jjiitv.jamjam.entities.Bookmark;
import ir.jjiitv.jamjam.entities.User;
import ir.jjiitv.jamjam.entities.Video;
import ir.jjiitv.jamjam.repositories.BookmarkRepository;
import ir.jjiitv.jamjam.repositories.VideoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class BookmarkService {

    @Autowired
    private  BookmarkRepository bookmarkRepository;
    @Autowired
    private  VideoRepository videoRepository;

    /**
     * Toggle a bookmark for the given user and video.
     * Returns a message indicating the action taken.
     */
    public String toggleBookmark(User user, Long videoId) {
        Optional<Video> videoOpt = videoRepository.findById(videoId);
        if (videoOpt.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Video not found.");
        }
        Video video = videoOpt.get();

        Optional<Bookmark> optionalBookmark = bookmarkRepository.findByUserAndVideo(user, video);
        if (optionalBookmark.isEmpty()) {
            // Create new bookmark
            Bookmark newBookmark = new Bookmark();
            newBookmark.setUser(user);
            newBookmark.setVideo(video);
            bookmarkRepository.save(newBookmark);
            return "You bookmarked this video.";
        } else {
            // Remove existing bookmark (toggle off)
            bookmarkRepository.delete(optionalBookmark.get());
            return "You removed the bookmark for this video.";
        }
    }

    /**
     * Retrieve all bookmarks for the specified user.
     */
    public List<Bookmark> getBookmarksByUser(User user) {
        return bookmarkRepository.findByUserWithVideo(user);
    }
}
