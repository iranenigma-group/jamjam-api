package ir.jjiitv.jamjam.controllers;

import ir.jjiitv.jamjam.entities.MovingAd;
import ir.jjiitv.jamjam.services.MovingAdService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
public class MovingAdController {

    private final MovingAdService movingAdService;

    public MovingAdController(MovingAdService movingAdService) {
        this.movingAdService = movingAdService;
    }

    // GET /api/movingads - lists all moving ads.
    @GetMapping("/movingads")
    public ResponseEntity<List<MovingAd>> listMovingAds() {
        List<MovingAd> movingAds = movingAdService.getAllMovingAds();
        return ResponseEntity.ok(movingAds);
    }
}
