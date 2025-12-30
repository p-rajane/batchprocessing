package com.demo.batchprocessing.repository;

import com.demo.batchprocessing.entity.Person;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PersonRepository extends JpaRepository<Person, Long> {
}