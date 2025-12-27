package ir.jjiitv.jamjam.services;

import ir.jjiitv.jamjam.entities.Slider;
import ir.jjiitv.jamjam.repositories.SliderRepository;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.Optional;


import java.util.List;

@Service
public class SliderService {

    private final SliderRepository sliderRepository;

    public SliderService(SliderRepository sliderRepository) {
        this.sliderRepository = sliderRepository;
    }

    public List<Slider> getAllSliders() {
        return sliderRepository.findAll();
    }


    public Page<Slider> getAllSliders(Pageable pageable, String search) {
        if (search == null || search.trim().isEmpty()) {
            return sliderRepository.findAll(pageable);
        } else {
            return sliderRepository.findByTitleContainingIgnoreCaseOrSummaryContainingIgnoreCaseOrLink_TitleContainingIgnoreCase(
                    search, search, search, pageable);
        }
    }

    public Optional<Slider> getSliderById(Long id) {
        return sliderRepository.findById(id);
    }

    public Slider createSlider(Slider slider) {
        return sliderRepository.save(slider);
    }

    public Slider updateSlider(Long id, Slider sliderDetails) {
        return sliderRepository.findById(id)
                .map(slider -> {
                    slider.setTitle(sliderDetails.getTitle());
                    slider.setPoster(sliderDetails.getPoster());
                    slider.setSummary(sliderDetails.getSummary());
                    slider.setScore(sliderDetails.getScore());
                    slider.setVideo(sliderDetails.getVideo());
                    slider.setOrder(sliderDetails.getOrder());
                    slider.setLink(sliderDetails.getLink());
                    return sliderRepository.save(slider);
                }).orElseThrow(() -> new RuntimeException("Slider not found with id " + id));
    }

    public void deleteSlider(Long id) {
        sliderRepository.deleteById(id);
    }

}
