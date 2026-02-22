package com.backend.rest.entity;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class PersonTest {


    @Test
    public void testPersonProperties() {
        Integer id = 1;
        String firstName = "Jyothi";
        String lastName = "Kadiyam";
        Address personAddress = new Address(1, "Test Landmark", "Test City", "Test State" , "Test Country", "12345");
        Contact personContact = new Contact(1, "test@example.com", "1234567890", "http://www.linkedin.com/test");

        Person person = new Person(id, firstName, lastName, personAddress, personContact);

        assertEquals(id, person.getId());
        assertEquals(firstName, person.getFirstName());
        assertEquals(lastName, person.getLastName());
        assertEquals(personAddress, person.getPersonAddress());
        assertEquals(personContact, person.getPersonContact());
    }

    @Test
    public void testPersonConstructor() {
        Integer id = 1;
        String firstName = "Jyothi";
        String lastName = "Kadiyam";
        Address personAddress = new Address(1, "Test Landmark", "Test City", "Test State" , "Test Country", "12345");
        Contact personContact = new Contact(1, "test@example.com", "1234567890", "http://www.linkedin.com/test");

        Person person = new Person(id, firstName, lastName, personAddress, personContact);

        assertEquals(id, person.getId());
        assertEquals(firstName, person.getFirstName());
        assertEquals(lastName, person.getLastName());
        assertEquals(personAddress, person.getPersonAddress());
        assertEquals(personContact, person.getPersonContact());
    }

    @Test
    public void testPersonDefaultConstructor() {
        Person person = new Person();

        assertNull(person.getId());
        assertNull(person.getFirstName());
        assertNull(person.getLastName());
        assertNull(person.getPersonAddress());
        assertNull(person.getPersonContact());
    }

}
