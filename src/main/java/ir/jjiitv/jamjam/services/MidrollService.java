package ir.jjiitv.jamjam.services;

import ir.jjiitv.jamjam.entities.Midroll;
import ir.jjiitv.jamjam.repositories.MidrollRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class MidrollService {
    @Autowired
    private MidrollRepository midrollRepository;

    public Page<Midroll> getAllMidrolls(Pageable pageable, String search) {
        if (search == null || search.trim().isEmpty()) {
            return midrollRepository.findAll(pageable);
        } else {
            return midrollRepository.findByTitleContainingIgnoreCase(search, pageable);
        }
    }

    public Optional<Midroll> getMidrollById(Long id) {
        return midrollRepository.findById(id);
    }

    public Midroll createMidroll(Midroll midroll) {
        return midrollRepository.save(midroll);
    }

    public Midroll updateMidroll(Long id, Midroll midrollDetails) {
        return midrollRepository.findById(id)
                .map(midroll -> {
                    midroll.setTitle(midrollDetails.getTitle());
                    midroll.setTimestampInput(midrollDetails.getTimestampInput());
                    midroll.setAds(midrollDetails.getAds());
                    midroll.setObject(midrollDetails.getObject());
                    // If you have conversion logic to update timestampSeconds based on timestampInput, add it here.
                    return midrollRepository.save(midroll);
                })
                .orElseThrow(() -> new RuntimeException("Midroll not found with id " + id));
    }

    public void deleteMidroll(Long id) {
        midrollRepository.deleteById(id);
    }

}
