package ir.jjiitv.jamjam.controllers.admin;

import ir.jjiitv.jamjam.dto.ContactDTO;
import ir.jjiitv.jamjam.entities.Contact;
import ir.jjiitv.jamjam.services.ContactService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.Map;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/admin/contactus")
public class ContactAdminController {

    @Autowired
    private ContactService contactService;


    // Read all Contacts
    //todo search
    @GetMapping("")
    public ResponseEntity<Page<Contact>> getAllContacts(Pageable pageable) {
        Page<Contact> contacts = contactService.getAllContacts(pageable);
        return ResponseEntity.ok(contacts);
    }
    // Read a single Contact by id
    @GetMapping("/{id}")
    public ResponseEntity<?> getContactById(@PathVariable Long id) {
        Contact contact = contactService.getContactById(id);
        if (contact != null) {
            return ResponseEntity.ok(contact);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("message", "Contact not found"));
        }
    }

    // Update an existing Contact
//    @PutMapping("/{id}")
    public ResponseEntity<?> updateContact(@PathVariable Long id, @Valid @RequestBody ContactDTO contactDTO) {
        // Map DTO to entity. Here we assume that Contact entity has a setId method.
        Contact contactToUpdate = new Contact(contactDTO.getName(),
                contactDTO.getEmail(),
                contactDTO.getPhone(),
                contactDTO.getMessage());
        contactToUpdate.setId(id);
        Contact updatedContact = contactService.updateContact(contactToUpdate);
        if (updatedContact != null) {
            return ResponseEntity.ok(updatedContact);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("message", "Contact not found"));
        }
    }

    // Delete a Contact by id
//    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteContact(@PathVariable Long id) {
        boolean deleted = contactService.deleteContact(id);
        if (deleted) {
            return ResponseEntity.ok(Map.of("message", "Contact deleted successfully"));
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("message", "Contact not found"));
        }
    }

    // Create a new Contact
//    @PostMapping("")
    public ResponseEntity<?> createContact(@Valid @RequestBody ContactDTO contactDTO) {
        // Map DTO to entity
        Contact contact = new Contact(contactDTO.getName(),
                contactDTO.getEmail(),
                contactDTO.getPhone(),
                contactDTO.getMessage());
        contactService.createContact(contact);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("message", "پیام شما با موفقیت ارسال گردید"));
    }

}
