package com.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.demo.entity.Person;
import com.demo.repository.PersonRepository;

@Service
public class PersonServiceImpl implements PersonService {

    @Autowired
    private PersonRepository repository;

    @Override
    public Person createPerson(Person person) {
        return repository.save(person);
    }

    @Override
    @Cacheable(value = "persons", key = "#id")
    public Optional<Person> getPerson(Long id) {
        return repository.findById(id);
    }

    @Override
    public Person updatePerson(Long id, Person person) {
        return repository.findById(id).map(existing -> {
            existing.setFirstName(person.getFirstName());
            existing.setLastName(person.getLastName());
            existing.setEmail(person.getEmail());
            existing.setVoterCardNumber(person.getVoterCardNumber());
            existing.setConstituencyId(person.getConstituencyId());
            return repository.save(existing);
        }).orElseThrow(() -> new RuntimeException("Person not found"));
    }

    @Override
    public Page<Person> getAllPersons(Pageable pageable) {
        return repository.findAll(pageable);
    }

    @Override
    public List<Person> searchByName(String name) {
        return repository.findByFirstNameContaining(name);
    }
}
