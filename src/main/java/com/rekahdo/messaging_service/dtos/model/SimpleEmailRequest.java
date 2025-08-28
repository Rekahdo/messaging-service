package com.rekahdo.messaging_service.dtos.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
public class SimpleEmailRequest {

	@Email(message = "toEmail contains and invalid email address")
	@NotNull(message = "toEmail can not be null")
	private String toEmail;

	@NotNull(message = "subject can not be null")
	private String subject;

	@NotNull(message = "text can not be null")
	private String text;


}