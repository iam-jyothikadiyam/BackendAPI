package com.backend.rest.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.backend.rest.entity.Address;
import com.backend.rest.entity.Contact;
import com.backend.rest.entity.Person;
import com.backend.rest.service.PersonService;
import com.backend.rest.utils.Utils;

class PersonControllerTest {

	

	@InjectMocks
	private PersonController personController;

	@Mock
	private PersonService personService;

	@Mock
	private Utils utils;

	@BeforeEach
	public void setup() {
		personService = mock(PersonService.class);
		utils = mock(Utils.class);
		personController = new PersonController();
		MockitoAnnotations.initMocks(this);

	}

	@Test
	public void testSavePerson() {
		Address address = new Address(1, "Yenamalakuduru", "Vijayawada", "AndhraPradesh", "India", "520007");
		Contact contact = new Contact(1, "abc@gmail.com", "1234567890", "http:test.com");
		Person person = new Person(1, "Jyothi", "Kadiyam", address, contact);
		Person savedPerson = new Person(1, "Jyothi", "Kadiyam", address, contact);

		when(personService.savePerson(any())).thenReturn(savedPerson);
		when(utils.prepareResponse(savedPerson, HttpStatus.CREATED))
				.thenReturn(new ResponseEntity<>(savedPerson, HttpStatus.CREATED));

		ResponseEntity response = personController.savePerson(person);

		assertEquals(HttpStatus.CREATED, response.getStatusCode());
		assertEquals(savedPerson, response.getBody());

		// Verify that repository was called
		verify(personService, times(1)).savePerson(person);

	}

	@Test
	public void testFindAllPerson() {
		Address address = new Address(1, "Yenamalakuduru", "Vijayawada", "AndhraPradesh", "India", "520007");
		Contact contact = new Contact(1, "abc@gmail.com", "1234567890", "http:test.com");

		List<Person> persons = new ArrayList<Person>();
		persons.add(new Person(1, "Gayathri", "Kadiyam", address, contact));

		when(personService.findPerson()).thenReturn(persons);
		when(utils.prepareResponse(persons, HttpStatus.OK)).thenReturn(new ResponseEntity<>(persons, HttpStatus.OK));

		ResponseEntity response = personController.findAllPerson();
		assertEquals(HttpStatus.OK, response.getStatusCode());
		assertEquals(persons, response.getBody());

	}

	@Test
	public void testFindPersonById() {
		Integer personId = 1;
		Address address = new Address(1, "Yenamalakuduru", "Vijayawada", "AndhraPradesh", "India", "520007");
		Contact contact = new Contact(1, "abc@gmail.com", "1234567890", "http:test.com");
		Person person = new Person(1, "Gayathri", "Kadiyam", address, contact);

		when(personService.findPerson(personId)).thenReturn(person);
		when(utils.prepareResponse(person, HttpStatus.OK)).thenReturn(new ResponseEntity<>(person, HttpStatus.OK));

		ResponseEntity response = personController.findPerson(personId);
		assertEquals(HttpStatus.OK, response.getStatusCode());
		assertEquals(person, response.getBody());

	}

	@Test
	public void testRemovePerson() {
		Integer personId = 1;
		String responseMessage = "Person removed successfully";

		when(personService.removePerson(personId)).thenReturn(responseMessage);
		when(utils.prepareResponse(responseMessage, HttpStatus.OK))
				.thenReturn(new ResponseEntity<>(responseMessage, HttpStatus.OK));

		ResponseEntity response = personController.removePerson(personId);
		assertEquals(HttpStatus.OK, response.getStatusCode());
		assertEquals(responseMessage, response.getBody());

	}
}
