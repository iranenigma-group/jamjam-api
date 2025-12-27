package ir.jjiitv.jamjam.controllers.admin;


import ir.jjiitv.jamjam.entities.FileRecord;
import ir.jjiitv.jamjam.services.FileManagerService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Enumeration;
import java.util.Optional;

@RestController
@RequestMapping("/admin/filemanager")
public class FileManagerController {

    @Autowired
    private FileManagerService fileManagerService;


    @PostMapping("/upload")
    public ResponseEntity<FileRecord> uploadFile(
            @RequestParam("file") MultipartFile file,
            @RequestParam(value = "folder", required = false, defaultValue = "uploads") String folder,
            HttpServletRequest request) {

        System.out.println(">>>> Controller - Content-Type: " + request.getContentType());
        Enumeration<String> headerNames = request.getHeaderNames();
        while (headerNames.hasMoreElements()) {
            String name = headerNames.nextElement();
            System.out.println("Header: " + name + " = " + request.getHeader(name));
        }

        try {
            FileRecord record = fileManagerService.uploadAndSaveFile(file, folder);
            return ResponseEntity.ok(record);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }

    // GET endpoint to retrieve a paginated list of file records.
    @GetMapping
    public ResponseEntity<Page<FileRecord>> listFileRecords(
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "10") int size,
            @RequestParam(name = "type", required = false) String type,
            @RequestParam(name = "search", required = false) String search // NEW
    ) {
        boolean hasFilter = (type != null && !type.isBlank());

        Pageable pageable;
        if (hasFilter) {
            // for native queries → use DB column
            pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "created_at"));
        } else {
            // for derived queries → use entity property
            pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "createdAt"));
        }
        Page<FileRecord> records = fileManagerService.getFileRecords(pageable, type, search);
        return ResponseEntity.ok(records);
    }

    // GET endpoint to retrieve a single file record by its ID.
    @GetMapping("/{id}")
    public ResponseEntity<FileRecord> getFileRecordById(@PathVariable Long id) {
        return fileManagerService.getFileRecordById(id)
                .map(record -> ResponseEntity.ok(record))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteFileRecord(@PathVariable Long id) {
        try {
            fileManagerService.deleteFileRecord(id);
            return ResponseEntity.ok("File record deleted successfully.");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body(e.getMessage());
        }
    }

}
