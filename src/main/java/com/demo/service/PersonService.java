package com.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.demo.entity.Person;

public interface PersonService {
    Person createPerson(Person person);
    Optional<Person> getPerson(Long id);
    Person updatePerson(Long id, Person person);
    Page<Person> getAllPersons(Pageable pageable);
    List<Person> searchByName(String name);
}
