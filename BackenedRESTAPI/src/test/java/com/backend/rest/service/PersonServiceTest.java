package com.backend.rest.service;

import static org.junit.Assert.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.backend.rest.entity.Address;
import com.backend.rest.entity.Contact;
import com.backend.rest.entity.Person;
import com.backend.rest.repository.PersonRepository;

public class PersonServiceTest {
	@InjectMocks
	private PersonServiceImpl personService;

	@Mock
	private PersonRepository personRepository;

	@BeforeEach
	public void setup() {
		MockitoAnnotations.initMocks(this);
	}

	@Test
	public void testSavePerson() {
		Address address = new Address(1, "Yenamalakuduru", "Vijayawada", "AndhraPradesh", "India", "520007");
		Contact contact = new Contact(1, "abc@gmail.com", "1234567890", "http:test.com");
		Person person = new Person(1, "Jyothi", "Kadiyam", address, contact);
		Person savedPerson = new Person(1, "Jyothi", "Kadiyam", address, contact);

		when(personRepository.save(any())).thenReturn(person);

		Person returnedPerson = personService.savePerson(person);

		assertNotNull(savedPerson);
		assertEquals(savedPerson.getFirstName(), "Jyothi");
	}

	@Test
	public void testFindAllPerson() {
		List<Person> persons = new ArrayList<Person>();
		Address address = new Address(1, "Yenamalakuduru", "Vijayawada", "AndhraPradesh", "India", "520007");
		Contact contact = new Contact(1, "abc@gmail.com", "1234567890", "http:test.com");
		Person person = new Person(1, "Jyothi", "Kadiyam", address, contact);

		persons.add(new Person(1, "Jyothi", "Kadiyam", address, contact));
		persons.add(new Person(2, "Gayathri", "Kadiyam", address, contact));

		when(personRepository.findAll()).thenReturn(persons);

		List<Person> retrievedPersons = personService.findPerson();

		assertEquals(persons.size(), retrievedPersons.size());
	}

	@Test
	public void testFindPersonById() {

		Address address = new Address(2, "Yenamalakuduru", "Vijayawada", "AndhraPradesh", "India", "520007");
		Contact contact = new Contact(2, "abc@gmail.com", "1234567890", "http:test.com");
		Integer personId = 2;
		Person person = new Person(2, "Gayathri", "Kadiyam", address, contact);

		when(personRepository.findById(personId)).thenReturn(Optional.of(person));

		Person retrievedPerson = personService.findPerson(personId);

		assertNotNull(retrievedPerson);
	}

	@Test
	public void testRemovePersonExists() {
		Integer personId = 1;
		Address address = new Address(1, "Yenamalakuduru", "Vijayawada", "AndhraPradesh", "India", "520007");
		Contact contact = new Contact(1, "abc@gmail.com", "1234567890", "http:test.com");
		
		Optional<Person> personToDelete = Optional.of(new Person(2, "Jyothi", "Kadiyam", address, contact));

		when(personRepository.findById(personId)).thenReturn(personToDelete);

		String response = personService.removePerson(personId);

		assertEquals("Deleted successfully", response);
	}

	@Test
	public void testRemovePersonNotExists() {
		Integer personId = 1;
		Optional<Person> personToDelete = Optional.empty();

		when(personRepository.findById(personId)).thenReturn(personToDelete);

		String response = personService.removePerson(personId);

		assertEquals("Id Not Found !!", response);
	}
}
