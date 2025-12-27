package ir.jjiitv.jamjam.controllers;

import ir.jjiitv.jamjam.entities.Slider;
import ir.jjiitv.jamjam.services.SliderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class SliderController {

    private final SliderService sliderService;

    public SliderController(SliderService sliderService) {
        this.sliderService = sliderService;
    }

    @GetMapping("/sliders")
    public ResponseEntity<List<Slider>> getAllSliders() {
        List<Slider> sliders = sliderService.getAllSliders();
        return ResponseEntity.ok(sliders);
    }
}
