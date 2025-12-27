package ir.jjiitv.jamjam.services;

import ir.jjiitv.jamjam.entities.MovingAd;
import ir.jjiitv.jamjam.repositories.MovingAdRepository;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;
import java.util.List;

@Service
public class MovingAdService {

    private final MovingAdRepository movingAdRepository;

    public MovingAdService(MovingAdRepository movingAdRepository) {
        this.movingAdRepository = movingAdRepository;
    }

    public List<MovingAd> getAllMovingAds() {
        return movingAdRepository.findAll();
    }


    public Page<MovingAd> getAllMovingAds(Pageable pageable, String search) {
        if (search == null || search.trim().isEmpty()) {
            return movingAdRepository.findAll(pageable);
        } else {
            return movingAdRepository.findByTitleContainingIgnoreCase(search, pageable);
        }
    }

    public Optional<MovingAd> getMovingAdById(Long id) {
        return movingAdRepository.findById(id);
    }

    public MovingAd createMovingAd(MovingAd movingAd) {
        return movingAdRepository.save(movingAd);
    }

    public MovingAd updateMovingAd(Long id, MovingAd movingAdDetails) {
        return movingAdRepository.findById(id)
                .map(movingAd -> {
                    movingAd.setTitle(movingAdDetails.getTitle());
                    movingAd.setText(movingAdDetails.getText());
                    movingAd.setTimestampInput(movingAdDetails.getTimestampInput());
                    movingAd.setObject(movingAdDetails.getObject());
                    // Optionally, include conversion logic to update timestampSeconds based on timestampInput.
                    return movingAdRepository.save(movingAd);
                }).orElseThrow(() -> new RuntimeException("MovingAd not found with id " + id));
    }

    public void deleteMovingAd(Long id) {
        movingAdRepository.deleteById(id);
    }

}
