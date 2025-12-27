package ir.jjiitv.jamjam.services;

import ir.jjiitv.jamjam.entities.Season;
import ir.jjiitv.jamjam.repositories.SeasonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

@Service
public class SeasonService {

    @Autowired
    private SeasonRepository seasonRepository;

    public Optional<Season> getSeasonById(Long id) {
        return seasonRepository.findById(id);
    }

    public Page<Season> getAllSeasons(Pageable pageable, String search) {
        if (search == null || search.isEmpty()) {
            return seasonRepository.findAll(pageable);
        } else {
            return seasonRepository.findByNameContainingIgnoreCase(search, pageable);
        }
    }

    public Season createSeason(Season season) {
        return seasonRepository.save(season);
    }

    public Season updateSeason(Long id, Season seasonDetails) {
        return seasonRepository.findById(id)
                .map(season -> {
                    season.setName(seasonDetails.getName());
                    season.setNumber(seasonDetails.getNumber());
                    return seasonRepository.save(season);
                }).orElseThrow(() -> new RuntimeException("Season not found with id " + id));
    }

    public void deleteSeason(Long id) {
        seasonRepository.deleteById(id);
    }

}
