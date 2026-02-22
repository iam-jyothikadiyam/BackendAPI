package com.backend.rest.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "person")
public class Person {
	
	public Person(Integer id, String firstName, String lastName, Address personAddress, Contact personContact) {
		super();
		this.id = id;
		this.firstName = firstName;
		this.lastName = lastName;
		this.personAddress = personAddress;
		this.personContact = personContact;
	}

	public Person() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String firstName;

    private String lastName;

    @OneToOne(cascade = CascadeType.ALL)
    private Address personAddress;

    @OneToOne(cascade = CascadeType.ALL)
    private Contact personContact;
    
    

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public Address getPersonAddress() {
		return personAddress;
	}

	public void setPersonAddress(Address personAddress) {
		this.personAddress = personAddress;
	}

	public Contact getPersonContact() {
		return personContact;
	}

	public void setPersonContact(Contact personContact) {
		this.personContact = personContact;
	}

	
}
