package com.rekahdo.messaging_service.services;

import com.rekahdo.messaging_service.dtos.model.SimpleEmailRequest;
import com.rekahdo.messaging_service.dtos.model.TemplateEmailRequest;
import com.rekahdo.messaging_service.dtos.model.TwilioSmsRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.thymeleaf.context.Context;

@Service
@RequiredArgsConstructor
public class MessageService {

	private final EmailService emailService;
	private final TwilioService twilioService;

	public void sendSimpleEmail(SimpleEmailRequest request) {
		emailService.sendSimpleEmail(request);
	}

	public void sendTemplateEmail(TemplateEmailRequest request) {
		Context context = request.getContext().entrySet().stream()
				.filter(entry -> entry.getValue() != null)
				.collect(
						Context::new, // Supplier - creates new Context
						(ctx, entry) -> ctx.setVariable(entry.getKey(), entry.getValue()), // Accumulator
						(ctx1, ctx2) -> {} // Combiner
				);

		emailService.sendHtmlEmail(request, context);
	}

	public void sendTwilioSMS(TwilioSmsRequest request) {
		twilioService.sendTwilioSMS(request);
	}

}