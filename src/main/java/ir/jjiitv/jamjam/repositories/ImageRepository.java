package ir.jjiitv.jamjam.repositories;

import ir.jjiitv.jamjam.entities.Image;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ImageRepository extends JpaRepository<Image, Long> {
    // Search by image field (case-insensitive)
    Page<Image> findByImageContainingIgnoreCase(String image, Pageable pageable);

    // Find images that belong to a specific LiveIndex (by live id)
    Page<Image> findByLive_Id(Long liveId, Pageable pageable);

    // Find images that belong to a specific LiveIndex and match a search criteria in the image field
    Page<Image> findByLive_IdAndImageContainingIgnoreCase(Long liveId, String image, Pageable pageable);
}
