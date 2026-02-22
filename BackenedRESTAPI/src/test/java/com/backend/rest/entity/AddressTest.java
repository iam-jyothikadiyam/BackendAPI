package com.backend.rest.entity;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class AddressTest {

	@Test
	public void testAddressProperties() {
		Integer id = 1;
		String landMark = "Test Landmark";
		String city = "Test City";
		String state = "Test State";
		String country = "Test Country";
		String zipCode = "12345";

		Address address = new Address(id, landMark, city, state, country, zipCode);

		assertEquals(id, address.getId());
		assertEquals(landMark, address.getLandMark());
		assertEquals(city, address.getCity());
		assertEquals(state, address.getState());
		assertEquals(country, address.getCountry());
		assertEquals(zipCode, address.getZipCode());
	}

	@Test
	public void testAddressConstructor() {
		Integer id = 1;
		String landMark = "Test Landmark";
		String city = "Test City";
		String state = "Test State";
		String country = "Test Country";
		String zipCode = "12345";

		Address address = new Address(id, landMark, city, state, country, zipCode);

		assertEquals(id, address.getId());
		assertEquals(landMark, address.getLandMark());
		assertEquals(city, address.getCity());
		assertEquals(state, address.getState());
		assertEquals(country, address.getCountry());
		assertEquals(zipCode, address.getZipCode());
	}

	@Test
	public void testAddressDefaultConstructor() {
		Address address = new Address();

		assertNull(address.getId());
		assertNull(address.getLandMark());
		assertNull(address.getCity());
		assertNull(address.getState());
		assertNull(address.getCountry());
		assertNull(address.getZipCode());
	}

}
