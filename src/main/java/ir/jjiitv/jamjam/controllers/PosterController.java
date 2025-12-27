package ir.jjiitv.jamjam.controllers;
import ir.jjiitv.jamjam.entities.Poster;
import ir.jjiitv.jamjam.services.PosterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/poster")
public class PosterController {
    @Autowired
    private PosterService posterService;

    @GetMapping()
    public ResponseEntity<Poster> getActivePoster() {
        return posterService.getActivePoster()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
