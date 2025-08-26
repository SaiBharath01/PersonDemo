package com.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.demo.entity.Person;
import com.demo.model.PersonRequest;
import com.demo.model.PersonResponse;
import com.demo.service.PersonService;

@RestController
@RequestMapping("/api/v1/persons")
public class PersonController {

    @Autowired
    private PersonService personService;

    
    @PostMapping
    public ResponseEntity<PersonResponse> createPerson(@RequestBody PersonRequest request) {
        Person person = new Person(null, request.getFirstName(), request.getLastName(),
                request.getEmail(), request.getVoterCardNumber(), request.getConstituencyId());
        Person saved = personService.createPerson(person);
        return ResponseEntity.ok(new PersonResponse(saved.getId(), saved.getFirstName(),
                saved.getLastName(), saved.getEmail(), saved.getVoterCardNumber(),
                saved.getConstituencyId()));
    }

    
    @GetMapping("/{id}")
    public ResponseEntity<PersonResponse> getPerson(@PathVariable Long id) {
        return personService.getPerson(id)
                .map(p -> ResponseEntity.ok(new PersonResponse(
                        p.getId(), p.getFirstName(), p.getLastName(),
                        p.getEmail(), p.getVoterCardNumber(), p.getConstituencyId())))
                .orElse(ResponseEntity.notFound().build());
    }

     @PutMapping("/{id}")
    public ResponseEntity<PersonResponse> updatePerson(@PathVariable Long id, @RequestBody PersonRequest request) {
        Person updated = personService.updatePerson(id,
                new Person(id, request.getFirstName(), request.getLastName(),
                        request.getEmail(), request.getVoterCardNumber(), request.getConstituencyId()));
        return ResponseEntity.ok(new PersonResponse(updated.getId(), updated.getFirstName(),
                updated.getLastName(), updated.getEmail(), updated.getVoterCardNumber(),
                updated.getConstituencyId()));
    }

    // 4. Fetch all persons with pagination
    @GetMapping
    public ResponseEntity<Page<Person>> getAllPersons(@RequestParam(defaultValue = "0") int page,
                                                      @RequestParam(defaultValue = "5") int size) {
        return ResponseEntity.ok(personService.getAllPersons(PageRequest.of(page, size)));
    }

    // 5. Search persons by name
    @GetMapping("/search")
    public ResponseEntity<List<Person>> searchPersons(@RequestParam String name) {
        return ResponseEntity.ok(personService.searchByName(name));
    }
}
