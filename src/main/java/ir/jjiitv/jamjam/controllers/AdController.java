package ir.jjiitv.jamjam.controllers;

import ir.jjiitv.jamjam.dto.AdResponseDTO;
import ir.jjiitv.jamjam.entities.Ad;
import ir.jjiitv.jamjam.services.AdService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;

@RestController
public class AdController {

    private final AdService adService;

    public AdController(AdService adService) {
        this.adService = adService;
    }

    // GET /api/ads - Retrieves the first advertisement, increments its count, and returns it.
    @GetMapping("/ads")
    public ResponseEntity<List<AdResponseDTO>> getAd() {
        Ad ad = adService.getFirstAdAndIncrementCount();
        // Return a list containing the single ad.
        List<AdResponseDTO> response = Collections.singletonList(AdResponseDTO.fromEntity(ad));
        return ResponseEntity.ok(response);
    }
}
