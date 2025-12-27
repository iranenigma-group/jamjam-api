package ir.jjiitv.jamjam.services;

import ir.jjiitv.jamjam.entities.Poster;
import ir.jjiitv.jamjam.repositories.PosterRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class PosterService {

    @Autowired
    private PosterRepository posterRepository;

    public Page<Poster> getAllPosters(Pageable pageable, String search) {
        if (search == null || search.trim().isEmpty()) {
            return posterRepository.findAll(pageable);
        } else {
            return posterRepository.findByFileUrlContainingIgnoreCase(search, pageable);
        }
    }

    public Optional<Poster> getPosterById(Long id) {
        return posterRepository.findById(id);
    }

    public Poster createPoster(Poster poster) {
        if (poster.getActive() != null && poster.getActive()) {
            // Deactivate any other active posters before saving the new one.
            posterRepository.deactivateAll();
        }
        return posterRepository.save(poster);
    }

    public Poster updatePoster(Long id, Poster posterDetails) {
        return posterRepository.findById(id)
                .map(poster -> {
                    // Update the poster fields.
                    poster.setFileUrl(posterDetails.getFileUrl());
                    poster.setActive(posterDetails.getActive());
                    // If active is set to true on update, deactivate all other active posters.
                    if (posterDetails.getActive() != null && posterDetails.getActive()) {
                        posterRepository.deactivateOtherPosters(poster.getId());
                    }
                    return posterRepository.save(poster);
                })
                .orElseThrow(() -> new RuntimeException("Poster not found with id " + id));
    }

    public void deletePoster(Long id) {
        posterRepository.deleteById(id);
    }

    public Optional<Poster> getActivePoster() {
        return posterRepository.findByActiveTrue();
    }

}
