package com.backend.rest.utils;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.backend.rest.entity.Address;
import com.backend.rest.entity.Contact;
import com.backend.rest.entity.Person;

public class UtilsTest {

	private Utils utils = new Utils();

	@Test
	public void testPrepareResponseWithPersonNotNull() {
		Address address = new Address(1, "Yenamalakuduru", "Vijayawada", "AndhraPradesh", "India", "520007");
		Contact contact = new Contact(1, "abc@gmail.com", "1234567890", "http:test.com");
		Person person = new Person(1, "Jyothi", "Kadiyam", address, contact);
		HttpStatus status = HttpStatus.OK;

		ResponseEntity responseEntity = utils.prepareResponse(person, status);

		assertNotNull(responseEntity);
		assertEquals(status, responseEntity.getStatusCode());
		assertEquals(person, responseEntity.getBody());
	}

	@Test
	public void testPrepareResponseWithPersonNull() {
		Person person = null;
		HttpStatus status = HttpStatus.OK;

		ResponseEntity responseEntity = utils.prepareResponse(person, status);

		assertNotNull(responseEntity);
		assertEquals(HttpStatus.NOT_FOUND, responseEntity.getStatusCode());
		assertNull(responseEntity.getBody());
	}

	@Test
	public void testPrepareResponseWithListOfPersons() {
		Address address = new Address(1, "Yenamalakuduru", "Vijayawada", "AndhraPradesh", "India", "520007");
		Contact contact = new Contact(1, "abc@gmail.com", "1234567890", "http:test.com");

		List<Person> persons = new ArrayList<Person>();
		persons.add(new Person(1, "Jyothi", "Kadiyam", address, contact));
		HttpStatus status = HttpStatus.OK;

		ResponseEntity responseEntity = utils.prepareResponse(persons, status);

		assertNotNull(responseEntity);
		assertEquals(status, responseEntity.getStatusCode());
		assertEquals(persons, responseEntity.getBody());
	}

	@Test
	public void testPrepareResponseWithSuccessMessage() {
		String message = "Deleted successfully";
		HttpStatus status = HttpStatus.OK;

		ResponseEntity responseEntity = utils.prepareResponse(message, status);

		assertNotNull(responseEntity);
		assertEquals(status, responseEntity.getStatusCode());
		assertEquals(message, responseEntity.getBody());
	}

	@Test
	public void testPrepareResponseWithNotFoundMessage() {
		String message = "Id Not Found !!";
		HttpStatus status = HttpStatus.OK;

		ResponseEntity responseEntity = utils.prepareResponse(message, status);

		assertNotNull(responseEntity);
		assertEquals(HttpStatus.NOT_FOUND, responseEntity.getStatusCode());
		assertEquals(message, responseEntity.getBody());
	}

	@Test
	public void testPrepareResponseWithOtherMessage() {
		String message = "Some other message";
		HttpStatus status = HttpStatus.NOT_FOUND;

		ResponseEntity responseEntity = utils.prepareResponse(message, status);

		assertNotNull(responseEntity);
		assertEquals(status, responseEntity.getStatusCode());
		assertEquals(message, responseEntity.getBody());
	}

}
