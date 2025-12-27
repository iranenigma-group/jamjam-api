package ir.jjiitv.jamjam.services;

import ir.jjiitv.jamjam.entities.Person;
import ir.jjiitv.jamjam.repositories.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

@Service
public class PersonService {
    @Autowired
    private PersonRepository personRepository;

    public Optional<Person> getById(Long id) {
        return personRepository.findById(id);
    }

    public List<Person> findAllByIds(List<Long> ids) {
        return personRepository.findAllById(ids);
    }

    public Page<Person> getAllPersons(Pageable pageable ,  String search) {
        if (search == null || search.isEmpty()) {
            return personRepository.findAll(pageable);
        } else {
            // Search in both title and description fields (ignoring case)
            return personRepository.findByNameContainingIgnoreCaseOrBodyContainingIgnoreCase(search, search, pageable);
        }
    }

    public Optional<Person> getPersonById(Long id) {
        return personRepository.findById(id);
    }

    public Person createPerson(Person person) {
        return personRepository.save(person);
    }

    public Person updatePerson(Long id, Person personDetails) {
        return personRepository.findById(id).map(person -> {
            person.setName(personDetails.getName());
            person.setBody(personDetails.getBody());
            return personRepository.save(person);
        }).orElseThrow(() -> new RuntimeException("Person not found with id " + id));
    }

    public void deletePerson(Long id) {
        personRepository.deleteById(id);
    }

}