package com.backend.rest.utils;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import com.backend.rest.entity.Person;

@Component
public class Utils {
	
	public ResponseEntity prepareResponse(Person person, HttpStatus status) {
		if(person == null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(person);
		}
		return ResponseEntity.status(status).body(person);
	}
	
	public ResponseEntity prepareResponse(List<Person> persons, HttpStatus status) {
		return ResponseEntity.status(status).body(persons);
	}
	
	public ResponseEntity prepareResponse(String message, HttpStatus status) {
		if(message.equals(Constants.DELETED_SUCCESS)) {
			return ResponseEntity.status(status).body(message);
		}else {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(message);
		}
	}
 
}
