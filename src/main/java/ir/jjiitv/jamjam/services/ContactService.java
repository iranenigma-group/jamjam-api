package ir.jjiitv.jamjam.services;

import ir.jjiitv.jamjam.entities.Contact;
import ir.jjiitv.jamjam.repositories.ContactRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class ContactService {

    private final ContactRepository contactRepository;

    public ContactService(ContactRepository contactRepository) {
        this.contactRepository = contactRepository;
    }

    // Create a new Contact
    public Contact createContact(Contact contact) {
        return contactRepository.save(contact);
    }

    // Retrieve all contacts with pagination support
    public Page<Contact> getAllContacts(Pageable pageable) {
        return contactRepository.findAll(pageable);
    }

    // Retrieve a contact by its id
    public Contact getContactById(Long id) {
        Optional<Contact> contactOptional = contactRepository.findById(id);
        return contactOptional.orElse(null);
    }

    // Update an existing contact
    public Contact updateContact(Contact contact) {
        if (contactRepository.existsById(contact.getId())) {
            return contactRepository.save(contact);
        }
        return null;
    }

    // Delete a contact by its id
    public boolean deleteContact(Long id) {
        if (contactRepository.existsById(id)) {
            contactRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
