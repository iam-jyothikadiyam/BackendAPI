package com.backend.rest.service;

import java.util.List;

import com.backend.rest.entity.Person;

public interface PersonService {
    public Person savePerson(Person person);
    public List<Person> findPerson();
    public Person findPerson(Integer id);
    public String removePerson(Integer id);
}