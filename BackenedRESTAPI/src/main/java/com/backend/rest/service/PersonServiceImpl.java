package com.backend.rest.service;

import java.lang.StackWalker.Option;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.backend.rest.entity.Address;
import com.backend.rest.entity.Contact;
import com.backend.rest.entity.Person;
import com.backend.rest.repository.PersonRepository;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class PersonServiceImpl implements PersonService {

    @Autowired
    PersonRepository personRepository;
    

    @Override
    public Person savePerson(Person person) {
    	System.out.println(person);
        return personRepository.save(person);
    }

    @Override
    public List<Person> findPerson() {
        return personRepository.findAll();
    }

    @Override
    public Person findPerson(Integer id) {
        return personRepository.findById(id).orElse(null);
    }

    @Override
    public String removePerson(Integer id){
    	Optional<Person> personToDelete =  personRepository.findById(id);
    	if(personToDelete.isPresent()) {
            personRepository.deleteById(id);
            return "Deleted successfully";
    	}else {
    		return "Id Not Found !!";
    	}
    }
}
