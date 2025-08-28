package com.rekahdo.messaging_service.exceptions.classes;

import lombok.Getter;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

@Getter
public class NotFoundException extends ResponseStatusException {

	public NotFoundException() {
		super(HttpStatus.NOT_FOUND, " not found");
	}

	public NotFoundException(Long id) {
		super(HttpStatus.NOT_FOUND, String.format(" '%d' not found", id));
	}

	public NotFoundException(String name) {
		super(HttpStatus.NOT_FOUND, String.format(" '%s' not found", name));
	}

}