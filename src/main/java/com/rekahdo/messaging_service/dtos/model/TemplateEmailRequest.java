package com.rekahdo.messaging_service.dtos.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Map;

@NoArgsConstructor
@Getter
@Setter
public class TemplateEmailRequest {

	@Email(message = "toEmail contains and invalid email address")
	@NotNull(message = "toEmail can not be null")
	private String toEmail;

	@NotNull(message = "subject can not be null")
	private String subject;

	@NotNull(message = "template can not be null")
	private String template;

	@NotNull(message = "context can not be null")
	private Map<String, Object> context;


}