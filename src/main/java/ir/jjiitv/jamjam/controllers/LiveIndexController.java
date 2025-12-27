package ir.jjiitv.jamjam.controllers;

import ir.jjiitv.jamjam.dto.LiveIndexResponseDTO;
import ir.jjiitv.jamjam.entities.LiveIndex;
import ir.jjiitv.jamjam.services.LiveIndexService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
public class LiveIndexController {

    private final LiveIndexService liveIndexService;

    public LiveIndexController(LiveIndexService liveIndexService) {
        this.liveIndexService = liveIndexService;
    }

    // GET /api/live-index
    @GetMapping("/live-index")
    public ResponseEntity<List<LiveIndexResponseDTO>> getLiveIndices() {
        List<LiveIndex> liveIndices = liveIndexService.getAllLiveIndices();
        List<LiveIndexResponseDTO> dtos = liveIndices.stream()
                .map(LiveIndexResponseDTO::fromEntity)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }
}
