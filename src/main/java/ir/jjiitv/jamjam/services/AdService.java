package ir.jjiitv.jamjam.services;

import ir.jjiitv.jamjam.entities.Ad;
import ir.jjiitv.jamjam.repositories.AdRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

@Service
public class AdService {

    private final AdRepository adRepository;

    public AdService(AdRepository adRepository) {
        this.adRepository = adRepository;
    }

    public Ad getFirstAdAndIncrementCount() {
        Optional<Ad> optionalAd = adRepository.findFirstByOrderByIdAsc();
        if (optionalAd.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No advertisement found.");
        }
        Ad ad = optionalAd.get();
        // Increment the count field.
        ad.setCount(ad.getCount() + 1);
        // Save the updated count.
        return adRepository.save(ad);
    }


    public Page<Ad> getAllAds(Pageable pageable, String search) {
        if (search == null || search.trim().isEmpty()) {
            return adRepository.findAll(pageable);
        } else {
            return adRepository.findByAdStartContainingIgnoreCaseOrAdEndContainingIgnoreCaseOrObject_TitleContainingIgnoreCase(
                    search, search, search, pageable);
        }
    }

    public Optional<Ad> getAdById(Long id) {
        return adRepository.findById(id);
    }

    public Ad createAd(Ad ad) {
        return adRepository.save(ad);
    }

    public Ad updateAd(Long id, Ad adDetails) {
        return adRepository.findById(id)
                .map(ad -> {
                    ad.setAdStart(adDetails.getAdStart());
                    ad.setAdEnd(adDetails.getAdEnd());
                    ad.setCount(adDetails.getCount());
                    ad.setObject(adDetails.getObject());
                    return adRepository.save(ad);
                }).orElseThrow(() -> new RuntimeException("Ad not found with id " + id));
    }

    public void deleteAd(Long id) {
        adRepository.deleteById(id);
    }

}
