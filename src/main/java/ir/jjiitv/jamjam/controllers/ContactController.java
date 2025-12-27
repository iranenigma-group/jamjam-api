package ir.jjiitv.jamjam.controllers;

import ir.jjiitv.jamjam.dto.ContactDTO;
import ir.jjiitv.jamjam.entities.Contact;
import ir.jjiitv.jamjam.services.ContactService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/contactus")
public class ContactController {

    @Autowired
    private  ContactService contactService;


    @PostMapping("")
    public ResponseEntity<?> createContact(@Valid @RequestBody ContactDTO contactDTO) {

        // Map DTO to entity
        Contact contact = new Contact(contactDTO.getName() , contactDTO.getEmail(), contactDTO.getPhone(), contactDTO.getMessage());

        contactService.createContact(contact);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("message", "پیام شما با موفقیت ارسال گردید"));
    }
}
