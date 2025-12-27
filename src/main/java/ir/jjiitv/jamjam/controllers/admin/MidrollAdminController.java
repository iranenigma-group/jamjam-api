package ir.jjiitv.jamjam.controllers.admin;

import ir.jjiitv.jamjam.dto.MidrollCreateDto;
import ir.jjiitv.jamjam.entities.Midroll;
import ir.jjiitv.jamjam.entities.Object;
import ir.jjiitv.jamjam.services.MidrollService;
import ir.jjiitv.jamjam.services.ObjectService;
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
@RequestMapping("/admin/midrolls")
public class MidrollAdminController {
    @Autowired
    private MidrollService midrollService;

    @Autowired
    private ObjectService objectService;

    // GET: Retrieve paginated list of Midrolls sorted by descending createdAt with optional search by title
    @GetMapping
    public ResponseEntity<Page<Midroll>> getAllMidrolls(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String search) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        Page<Midroll> midrolls = midrollService.getAllMidrolls(pageable, search);
        return ResponseEntity.ok(midrolls);
    }

    // GET: Retrieve a single Midroll by id
    @GetMapping("/{id}")
    public ResponseEntity<Midroll> getMidrollById(@PathVariable Long id) {
        return midrollService.getMidrollById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST: Create a new Midroll using MidrollCreateDto (request DTO only)
    @PostMapping
    public ResponseEntity<Midroll> createMidroll(@RequestBody @Valid MidrollCreateDto createDto) {
        Midroll midroll = new Midroll();
        BeanUtils.copyProperties(createDto, midroll);
        // Load the related Object entity using the provided objectId from the DTO
        Object relatedObject = objectService.getObjectById(createDto.getObjectId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Object not found with id " + createDto.getObjectId()));
        midroll.setObject(relatedObject);
        Midroll createdMidroll = midrollService.createMidroll(midroll);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdMidroll);
    }

    // PUT: Update an existing Midroll using MidrollUpdateDto (request DTO only)
    @PutMapping("/{id}")
    public ResponseEntity<Midroll> updateMidroll(@PathVariable Long id, @RequestBody @Valid MidrollCreateDto updateDto) {
        Midroll existingMidroll = midrollService.getMidrollById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Midroll not found with id " + id));
        BeanUtils.copyProperties(updateDto, existingMidroll);
        // Update the related Object entity
        Object relatedObject = objectService.getObjectById(updateDto.getObjectId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Object not found with id " + updateDto.getObjectId()));
        existingMidroll.setObject(relatedObject);
        Midroll updatedMidroll = midrollService.updateMidroll(id, existingMidroll);
        return ResponseEntity.ok(updatedMidroll);
    }

    // DELETE: Delete a Midroll by id
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMidroll(@PathVariable Long id) {
        midrollService.deleteMidroll(id);
        return ResponseEntity.noContent().build();
    }

}
