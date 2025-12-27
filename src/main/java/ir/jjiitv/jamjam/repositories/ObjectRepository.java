package ir.jjiitv.jamjam.repositories;

import ir.jjiitv.jamjam.entities.Object;
import ir.jjiitv.jamjam.entities.Video;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;

import java.util.List;

@Repository
public interface ObjectRepository extends JpaRepository<Object, Long> {

    List<Object> findByVideo(Video video);

    List<Object> findByVideoAndBroadcastDateLessThanEqual(Video video, LocalDateTime now);

    Page<Object> findByTitleContainingIgnoreCaseOrDescriptionContainingIgnoreCase(String title, String description, Pageable pageable);

    @Query("""
    SELECT o FROM Object o
    WHERE (:videoId IS NULL OR o.video.id = :videoId)
      AND (
        :search IS NULL OR :search = '' OR
        LOWER(o.title) LIKE LOWER(CONCAT('%', :search, '%')) OR
        LOWER(o.description) LIKE LOWER(CONCAT('%', :search, '%'))
      )
  """)
    Page<Object> search(
            @Param("search") String search,
            @Param("videoId") Long videoId,
            Pageable pageable
    );


    @Modifying
    @Transactional  // <<— ad
    @Query("UPDATE ir.jjiitv.jamjam.entities.Object o SET o.video = NULL WHERE o.video.id = :videoId")
    int clearVideoByVideoId(@Param("videoId") Long videoId);
}
