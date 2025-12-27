package ir.jjiitv.jamjam.controllers;

import ir.jjiitv.jamjam.entities.Cards;
import ir.jjiitv.jamjam.services.CardsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class CardsController {

    private final CardsService cardsService;

    public CardsController(CardsService cardsService) {
        this.cardsService = cardsService;
    }

    // GET /api/cards
    @GetMapping("/cards")
    public ResponseEntity<List<Cards>> listCards() {
        List<Cards> cards = cardsService.getAllCards();
        return ResponseEntity.ok(cards);
    }
}
