package com.rekahdo.messaging_service.dtos.model;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TwilioSmsRequest {

	@NotNull(message = "toPhoneNumber can not be null")
	private String toPhoneNumber;

	@NotNull(message = "subject can not be null")
	private String subject;

	@NotNull(message = "message can not be null")
	private String message;

}