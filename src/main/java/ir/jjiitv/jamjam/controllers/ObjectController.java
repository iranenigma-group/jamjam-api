package ir.jjiitv.jamjam.controllers;

import ir.jjiitv.jamjam.dto.ObjectResponseDTO;
import ir.jjiitv.jamjam.dto.UpdateWatchTimeDto;
import ir.jjiitv.jamjam.services.ObjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ir.jjiitv.jamjam.entities.Object;

import java.util.Optional;

@RestController
public class ObjectController {
    @Autowired
    private ObjectService ObjectService;

    // GET /api/objects/{id}/ - returns the object detail with related ad info
    @GetMapping("/objects/{id}")
    public ResponseEntity<ObjectResponseDTO> getObjectDetail(@PathVariable("id") Long id) {
        ObjectResponseDTO responseDTO = ObjectService.getObjectDetail(id);
        return ResponseEntity.ok(responseDTO);
    }

    @PostMapping("/object_watchtime/{id}")
    public ResponseEntity<?> updateWatchTime(@PathVariable Long id,
                                             @RequestBody UpdateWatchTimeDto watchTimeRequest) {
        Optional<Object> optionalObject = ObjectService.getObjectById(id);
        if (!optionalObject.isPresent()) {
            return ResponseEntity.notFound().build();
        }

        Object obj = optionalObject.get();
        // Update the watchTime using the helper method in your entity
        obj.addWatchTime(watchTimeRequest.getStartTime(), watchTimeRequest.getEndTime());
        ObjectService.save(obj);

        return ResponseEntity.ok("Watch time updated successfully");
    }
}
