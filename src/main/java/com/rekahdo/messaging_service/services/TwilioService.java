package com.rekahdo.messaging_service.services;

import com.rekahdo.messaging_service.dtos.model.TwilioSmsRequest;
import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class TwilioService {

//	@Value("${twilio.account.sid}")
	private String ACCOUNT_SID;

//	@Value("${twilio.auth.token}")
	private String AUTH_TOKEN;

//	@Value("${twilio.phone.number}")
	private String FROM_NUMBER;

	public void sendTwilioSMS(TwilioSmsRequest request) {
		if(ACCOUNT_SID == null || ACCOUNT_SID.isBlank())
			throw new ResponseStatusException(HttpStatus.EXPECTATION_FAILED, "twilio.account.sid in application.properties file is blank");

		if(AUTH_TOKEN == null || AUTH_TOKEN.isBlank())
			throw new ResponseStatusException(HttpStatus.EXPECTATION_FAILED, "twilio.auth.token in application.properties file is blank");

		if(FROM_NUMBER == null || FROM_NUMBER.isBlank())
			throw new ResponseStatusException(HttpStatus.EXPECTATION_FAILED, "twilio.phone.number in application.properties file is blank");

		try {
            Twilio.init(ACCOUNT_SID, AUTH_TOKEN);

			Message.creator(
					new PhoneNumber(request.getToPhoneNumber()),    // To number
					new PhoneNumber(FROM_NUMBER),  // From Twilio number
					request.getMessage()
			).create();

		}catch (Exception exception){
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, exception.getMessage());
		}
	}

}