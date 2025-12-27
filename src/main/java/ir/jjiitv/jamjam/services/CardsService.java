package ir.jjiitv.jamjam.services;

import ir.jjiitv.jamjam.entities.Cards;
import ir.jjiitv.jamjam.repositories.CardsRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CardsService {

    private final CardsRepository cardsRepository;

    public CardsService(CardsRepository cardsRepository) {
        this.cardsRepository = cardsRepository;
    }

    public List<Cards> getAllCards() {
        return cardsRepository.findAll();
    }


    public Page<Cards> getAllCards(Pageable pageable, String search) {
        if (search == null || search.trim().isEmpty()) {
            return cardsRepository.findAll(pageable);
        } else {
            return cardsRepository.findByTitleContainingIgnoreCase(search, pageable);
        }
    }

    public Optional<Cards> getCardsById(Long id) {
        return cardsRepository.findById(id);
    }

    public Cards createCards(Cards cards) {
        return cardsRepository.save(cards);
    }

    public Cards updateCards(Long id, Cards cardsDetails) {
        return cardsRepository.findById(id)
                .map(cards -> {
                    cards.setTitle(cardsDetails.getTitle());
                    cards.setTimestampInput(cardsDetails.getTimestampInput());
                    // Optionally, include logic to update timestampSeconds if needed.
                    cards.setObject(cardsDetails.getObject());
                    cards.setQuiz(cardsDetails.getQuiz());
                    return cardsRepository.save(cards);
                }).orElseThrow(() -> new RuntimeException("Cards not found with id " + id));
    }

    public void deleteCards(Long id) {
        cardsRepository.deleteById(id);
    }

}
