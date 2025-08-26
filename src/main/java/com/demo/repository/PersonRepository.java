package com.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.demo.entity.Person;

public interface PersonRepository extends JpaRepository<Person, Long> {
    List<Person> findByFirstNameContaining(String name);
}
