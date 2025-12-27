package ir.jjiitv.jamjam.controllers.admin;

import ir.jjiitv.jamjam.entities.UGC;
import ir.jjiitv.jamjam.services.UGCService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/ugc")
public class UGCAdminController {
    @Autowired
    private UGCService ugcService;


    // GET: Retrieve paginated list of UGCs sorted by descending createdAt
    @GetMapping("")
    public ResponseEntity<Page<UGC>> getAllUGCs(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String search) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        Page<UGC> ugcs = ugcService.getAllUGCs(pageable, search);
        return ResponseEntity.ok(ugcs);
    }


    // GET: Retrieve a single UGC by id
    @GetMapping("/{id}")
    public ResponseEntity<UGC> getUGCById(@PathVariable Long id) {
        return ugcService.getUGCById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
