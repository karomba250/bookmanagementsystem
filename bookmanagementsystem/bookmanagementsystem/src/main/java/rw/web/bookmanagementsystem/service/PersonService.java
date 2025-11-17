package rw.web.bookmanagementsystem.service;

import org.springframework.lang.NonNull;
import org.springframework.stereotype.Service;
import rw.web.bookmanagementsystem.module.Person;
import rw.web.bookmanagementsystem.repository.PersonRepository;

import java.util.List;
import java.util.Optional;

@Service
public class PersonService {

    private final PersonRepository repository;

    public PersonService(@NonNull PersonRepository repository) {
        this.repository = repository;
    }

    // Create a new person
    public Person create(@NonNull Person person) {
        return repository.save(person);
    }

    // Retrieve all persons
    public List<Person> getAll() {
        return repository.findAll();
    }

    // Retrieve a person by ID
    public Optional<Person> getById(@NonNull Long id) {
        return repository.findById(id);
    }

    // Update a person
    public Person update(@NonNull Long id, @NonNull Person updated) {
        return repository.findById(id).map(p -> {
            p.setFullName(updated.getFullName());
            p.setEmail(updated.getEmail());
            p.setPhoneNumber(updated.getPhoneNumber());
            p.setVillage(updated.getVillage());
            return repository.save(p);
        }).orElseThrow(() -> new RuntimeException("Person not found with id " + id));
    }

    // Delete a person
    public boolean delete(@NonNull Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }
}
