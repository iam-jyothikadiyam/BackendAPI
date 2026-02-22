package com.backend.rest.entity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Test;

class ContactTest {

	 @Test
	    public void testContactProperties() {
	        Integer id = 1;
	        String emailAddress = "test@example.com";
	        String mobileNumber = "1234567890";
	        String linkedinUrl = "http://www.linkedin.com/test";

	        Contact contact = new Contact(id, emailAddress, mobileNumber, linkedinUrl);

	        assertEquals(id, contact.getId());
	        assertEquals(emailAddress, contact.getEmailAddress());
	        assertEquals(mobileNumber, contact.getMobileNumber());
	        assertEquals(linkedinUrl, contact.getLinkedinUrl());
	    }

	    @Test
	    public void testContactConstructor() {
	        Integer id = 1;
	        String emailAddress = "test@example.com";
	        String mobileNumber = "1234567890";
	        String linkedinUrl = "http://www.linkedin.com/test";

	        Contact contact = new Contact(id, emailAddress, mobileNumber, linkedinUrl);

	        assertEquals(id, contact.getId());
	        assertEquals(emailAddress, contact.getEmailAddress());
	        assertEquals(mobileNumber, contact.getMobileNumber());
	        assertEquals(linkedinUrl, contact.getLinkedinUrl());
	    }

	    @Test
	    public void testContactDefaultConstructor() {
	        Contact contact = new Contact();

	        assertNull(contact.getId());
	        assertNull(contact.getEmailAddress());
	        assertNull(contact.getMobileNumber());
	        assertNull(contact.getLinkedinUrl());
	    }
}
