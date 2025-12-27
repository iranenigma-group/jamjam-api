package ir.jjiitv.jamjam.services;

import ir.jjiitv.jamjam.entities.PictureAd;
import ir.jjiitv.jamjam.repositories.PictureAdRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class PictureAdService {
    @Autowired
    private PictureAdRepository pictureAdRepository;

    public Page<PictureAd> getAllPictureAds(Pageable pageable, String search) {
        if (search == null || search.trim().isEmpty()) {
            return pictureAdRepository.findAll(pageable);
        } else {
            return pictureAdRepository.findByTitleContainingIgnoreCase(search, pageable);
        }
    }

    public Optional<PictureAd> getPictureAdById(Long id) {
        return pictureAdRepository.findById(id);
    }

    public PictureAd createPictureAd(PictureAd pictureAd) {
        return pictureAdRepository.save(pictureAd);
    }

    public PictureAd updatePictureAd(Long id, PictureAd pictureAdDetails) {
        return pictureAdRepository.findById(id)
                .map(pictureAd -> {
                    pictureAd.setTitle(pictureAdDetails.getTitle());
                    pictureAd.setTimestampInput(pictureAdDetails.getTimestampInput());
                    pictureAd.setAds(pictureAdDetails.getAds());
//                    pictureAd.setImageUrl(pictureAdDetails.getImageUrl());
                    pictureAd.setHold(pictureAdDetails.getHold());
                    pictureAd.setObject(pictureAdDetails.getObject());
                    // Optionally, add conversion logic for timestampSeconds from timestampInput if needed.
                    return pictureAdRepository.save(pictureAd);
                }).orElseThrow(() -> new RuntimeException("PictureAd not found with id " + id));
    }

    public void deletePictureAd(Long id) {
        pictureAdRepository.deleteById(id);
    }

}
