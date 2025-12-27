package ir.jjiitv.jamjam.repositories;

import ir.jjiitv.jamjam.entities.FileRecord;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface FileRecordRepository extends JpaRepository<FileRecord, Long> {

    // Simple search (no type)
    Page<FileRecord> findByFileNameContainingIgnoreCase(String fileName, Pageable pageable);

    // ---- Type-only filters (native, Postgres-friendly) ----
    @Query(
            value = """
                    SELECT * FROM file_records f
                    WHERE LOWER(f.file_name) SIMILAR TO '%%\\.(mp4|avi|mkv|mov|wmv|webm)'
                    """,
            countQuery = """
                    SELECT COUNT(*) FROM file_records f
                    WHERE LOWER(f.file_name) SIMILAR TO '%%\\.(mp4|avi|mkv|mov|wmv|webm)'
                    """,
            nativeQuery = true
    )
    Page<FileRecord> findVideos(Pageable pageable);

    @Query(
            value = """
                    SELECT * FROM file_records f
                    WHERE LOWER(f.file_name) SIMILAR TO '%%\\.(png|jpg|jpeg|gif|bmp|webp)'
                    """,
            countQuery = """
                    SELECT COUNT(*) FROM file_records f
                    WHERE LOWER(f.file_name) SIMILAR TO '%%\\.(png|jpg|jpeg|gif|bmp|webp)'
                    """,
            nativeQuery = true
    )
    Page<FileRecord> findImages(Pageable pageable);

    @Query(
            value = """
                    SELECT * FROM file_records f
                    WHERE LOWER(f.file_name) SIMILAR TO '%%\\.(srt|vtt|sub)'
                    """,
            countQuery = """
                    SELECT COUNT(*) FROM file_records f
                    WHERE LOWER(f.file_name) SIMILAR TO '%%\\.(srt|vtt|sub)'
                    """,
            nativeQuery = true
    )
    Page<FileRecord> findSubtitles(Pageable pageable);

    // ---- Type + search combined ----
    @Query(
            value = """
                    SELECT * FROM file_records f
                    WHERE LOWER(f.file_name) LIKE LOWER(CONCAT('%', :term, '%'))
                      AND LOWER(f.file_name) SIMILAR TO '%%\\.(mp4|avi|mkv|mov|wmv|webm)'
                    """,
            countQuery = """
                    SELECT COUNT(*) FROM file_records f
                    WHERE LOWER(f.file_name) LIKE LOWER(CONCAT('%', :term, '%'))
                      AND LOWER(f.file_name) SIMILAR TO '%%\\.(mp4|avi|mkv|mov|wmv|webm)'
                    """,
            nativeQuery = true
    )
    Page<FileRecord> findVideosBySearch(@Param("term") String term, Pageable pageable);

    @Query(
            value = """
                    SELECT * FROM file_records f
                    WHERE LOWER(f.file_name) LIKE LOWER(CONCAT('%', :term, '%'))
                      AND LOWER(f.file_name) SIMILAR TO '%%\\.(png|jpg|jpeg|gif|bmp|webp)'
                    """,
            countQuery = """
                    SELECT COUNT(*) FROM file_records f
                    WHERE LOWER(f.file_name) LIKE LOWER(CONCAT('%', :term, '%'))
                      AND LOWER(f.file_name) SIMILAR TO '%%\\.(png|jpg|jpeg|gif|bmp|webp)'
                    """,
            nativeQuery = true
    )
    Page<FileRecord> findImagesBySearch(@Param("term") String term, Pageable pageable);

    @Query(
            value = """
                    SELECT * FROM file_records f
                    WHERE LOWER(f.file_name) LIKE LOWER(CONCAT('%', :term, '%'))
                      AND LOWER(f.file_name) SIMILAR TO '%%\\.(srt|vtt|sub)'
                    """,
            countQuery = """
                    SELECT COUNT(*) FROM file_records f
                    WHERE LOWER(f.file_name) LIKE LOWER(CONCAT('%', :term, '%'))
                      AND LOWER(f.file_name) SIMILAR TO '%%\\.(srt|vtt|sub)'
                    """,
            nativeQuery = true
    )
    Page<FileRecord> findSubtitlesBySearch(@Param("term") String term, Pageable pageable);
}

