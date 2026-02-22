package com.backend.rest.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.backend.rest.entity.Person;
import com.backend.rest.service.PersonService;
import com.backend.rest.utils.Utils;

@RestController
@RequestMapping("/backend")
public class PersonController {

    @Autowired
    PersonService personService;
    
    @Autowired
    Utils utils;

    @PostMapping("person")
    public ResponseEntity savePerson(@RequestBody Person person) {
        Person savedPerson = personService.savePerson(person);
        return utils.prepareResponse(savedPerson, HttpStatus.CREATED);
    }
    @GetMapping("person")
    public ResponseEntity findAllPerson() {
        List<Person> persons = personService.findPerson();
        return utils.prepareResponse(persons, HttpStatus.OK);
    }
    @GetMapping("person/{id}")
    public ResponseEntity findPerson(@PathVariable Integer id) {
        Person person = personService.findPerson(id);
        return utils.prepareResponse(person, HttpStatus.OK);
    }
    @DeleteMapping("person/{id}")
    public ResponseEntity removePerson(@PathVariable Integer id) {
        String response = personService.removePerson(id);
        return utils.prepareResponse(response, HttpStatus.OK);
    }
}
