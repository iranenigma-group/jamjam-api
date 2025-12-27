package ir.jjiitv.jamjam.repositories;

import ir.jjiitv.jamjam.entities.Genre;
import ir.jjiitv.jamjam.entities.Video;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.time.LocalDateTime;


@Repository
public interface VideoRepository extends JpaRepository<Video, Long>, JpaSpecificationExecutor<Video> {

    Page<Video> findAll(Pageable pageable);

    Page<Video> findByTypeIdAndBroadcastDateLessThanEqual(Long typeId, LocalDateTime currentTime, Pageable pageable);

    // When no type filter is provided, just filter by broadcast date
    Page<Video> findByBroadcastDateLessThanEqual(LocalDateTime currentTime, Pageable pageable);

    // VideoDetailView: Atomically increment views.
    @Modifying
    @Query("UPDATE Video v SET v.views = v.views + 1 WHERE v.id = :id")
    int incrementViews(@Param("id") Long id);

    @Query(value = "SELECT DISTINCT v.* FROM video v " +
            "LEFT JOIN video_category vc ON v.id = vc.video_id " +
            "LEFT JOIN genre g ON vc.genre_id = g.id " +
            "WHERE (:title IS NULL OR LOWER(CAST(v.title AS text)) LIKE LOWER(CONCAT('%', :title, '%'))) " +
            "  AND (:type IS NULL OR v.type_id = CAST(:type AS bigint)) " +
            "  AND (:score IS NULL OR CAST(v.score AS double precision) >= :score) " +
            "  AND (:date IS NULL OR v.date = :date) " +
            "  AND (:category IS NULL OR g.slug = :category) " +
            "  AND (:audienceAge IS NULL OR v.audience_age <= :audienceAge) " +
            "  AND (:country IS NULL OR LOWER(CAST(v.country AS text)) LIKE LOWER(CONCAT('%', :country, '%'))) " +
            "  AND v.broadcast_date <= :now",
            nativeQuery = true)
    Page<Video> searchVideos(@Param("title") String title,
                             @Param("type") Integer type,
                             @Param("score") Double score,
                             @Param("date") Integer date,
                             @Param("category") String category,
                             @Param("audienceAge") Integer audienceAge,
                             @Param("country") String country,
                             @Param("now") LocalDateTime now,
                             Pageable pageable);


    List<Video> findDistinctTop5ByCategoryInAndBroadcastDateLessThanEqualAndIdNot(List<Genre> categories, LocalDateTime currentTime, Long id);


    Page<Video> findByTitleContainingIgnoreCaseOrSummaryContainingIgnoreCaseOrLanguageContainingIgnoreCaseOrCountryContainingIgnoreCase(
            String title,
            String summary,
            String language,
            String country,
            Pageable pageable);
}
