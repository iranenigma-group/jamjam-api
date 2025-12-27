package ir.jjiitv.jamjam.controllers.admin;

import ir.jjiitv.jamjam.dto.CardsCreateDto;
import ir.jjiitv.jamjam.entities.Cards;
import ir.jjiitv.jamjam.entities.Object;
import ir.jjiitv.jamjam.entities.SerializedQuiz;
import ir.jjiitv.jamjam.services.CardsService;
import ir.jjiitv.jamjam.services.ObjectService;
import ir.jjiitv.jamjam.services.SerializedQuizService;
import jakarta.validation.Valid;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/admin/cards")
public class CardsAdminController {
    @Autowired
    private CardsService cardsService;

    @Autowired
    private ObjectService objectService;           // Service to load related Object entity

    @Autowired
    private SerializedQuizService serializedQuizService;   // Service to load related SerializedQuiz entity

    // GET: Retrieve paginated list of Cards sorted by descending createdAt with optional search by title
    @GetMapping
    public ResponseEntity<Page<Cards>> getAllCards(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String search) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        Page<Cards> cardsPage = cardsService.getAllCards(pageable, search);
        return ResponseEntity.ok(cardsPage);
    }

    // GET: Retrieve a single Cards record by id
    @GetMapping("/{id}")
    public ResponseEntity<Cards> getCardsById(@PathVariable Long id) {
        return cardsService.getCardsById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST: Create a new Cards using CardsCreateDto (request DTO only)
    @PostMapping
    public ResponseEntity<Cards> createCards(@RequestBody @Valid CardsCreateDto createDto) {
        Cards cards = new Cards();
        BeanUtils.copyProperties(createDto, cards);
        // Load the related Object entity based on objectId from the DTO
        Object relatedObject = objectService.getObjectById(createDto.getObjectId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST,
                        "Object not found with id " + createDto.getObjectId()));
        cards.setObject(relatedObject);
        // Load the related SerializedQuiz entity based on quizId from the DTO
        SerializedQuiz relatedQuiz = serializedQuizService.getById(createDto.getQuizId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST,
                        "SerializedQuiz not found with id " + createDto.getQuizId()));
        cards.setQuiz(relatedQuiz);
        Cards createdCards = cardsService.createCards(cards);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdCards);
    }

    // PUT: Update an existing Cards record using CardsUpdateDto (request DTO only)
    @PutMapping("/{id}")
    public ResponseEntity<Cards> updateCards(@PathVariable Long id,
                                             @RequestBody @Valid CardsCreateDto updateDto) {
        Cards existingCards = cardsService.getCardsById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Cards not found with id " + id));
        BeanUtils.copyProperties(updateDto, existingCards);
        // Update the related Object entity from the DTO
        Object relatedObject = objectService.getObjectById(updateDto.getObjectId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST,
                        "Object not found with id " + updateDto.getObjectId()));
        existingCards.setObject(relatedObject);
        // Update the related SerializedQuiz entity from the DTO
        SerializedQuiz relatedQuiz = serializedQuizService.getById(updateDto.getQuizId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST,
                        "SerializedQuiz not found with id " + updateDto.getQuizId()));
        existingCards.setQuiz(relatedQuiz);
        Cards updatedCards = cardsService.updateCards(id, existingCards);
        return ResponseEntity.ok(updatedCards);
    }

    // DELETE: Delete a Cards record by id
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCards(@PathVariable Long id) {
        cardsService.deleteCards(id);
        return ResponseEntity.noContent().build();
    }

}
