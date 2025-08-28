package com.rekahdo.messaging_service.services;

import com.rekahdo.messaging_service.dtos.model.SimpleEmailRequest;
import com.rekahdo.messaging_service.dtos.model.TemplateEmailRequest;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import java.io.UnsupportedEncodingException;

@Service
@RequiredArgsConstructor
@Setter
public class EmailService {

	private final JavaMailSender mailSender;
	private final TemplateEngine templateEngine;

	@Value("${spring.mail.username}")
	private String from;

	@Value("${spring.mail.password}")
	private String pass;

	@Value("${mail.sender.name}")
	private String senderName;

	public void sendSimpleEmail(SimpleEmailRequest request){
        SimpleMailMessage massage = new SimpleMailMessage();

		if(from.isBlank())
			throw new ResponseStatusException(HttpStatus.EXPECTATION_FAILED, "spring.mail.username in application.properties file is blank");

		if(pass.isBlank())
			throw new ResponseStatusException(HttpStatus.EXPECTATION_FAILED, "spring.mail.password in application.properties file is blank");

		if(senderName.isBlank())
			throw new ResponseStatusException(HttpStatus.EXPECTATION_FAILED, "mail.sender.name in application.properties file is blank");

        try {
            InternetAddress fromAddress = new InternetAddress(from, senderName);
			massage.setFrom(fromAddress.toString());
        } catch (UnsupportedEncodingException e) {
			massage.setFrom(from);
        }

		massage.setTo(request.getToEmail());
		massage.setSubject(request.getSubject());
		massage.setText(request.getText());

		mailSender.send(massage);
	}

	public void sendHtmlEmail(TemplateEmailRequest request, Context context) {
		MimeMessage message = mailSender.createMimeMessage();
		MimeMessageHelper helper = new MimeMessageHelper(message);
		try {
			helper.setTo(request.getToEmail());
			helper.setSubject(request.getSubject());
			helper.setFrom(from, senderName);

			String htmlContent = templateEngine.process(request.getTemplate(), context);
			helper.setText(htmlContent, true);
			mailSender.send(message);
		} catch (MessagingException | UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }
    }

}