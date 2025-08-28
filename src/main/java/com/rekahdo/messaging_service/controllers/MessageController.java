package com.rekahdo.messaging_service.controllers;

import com.rekahdo.messaging_service.dtos.model.SimpleEmailRequest;
import com.rekahdo.messaging_service.dtos.model.TemplateEmailRequest;
import com.rekahdo.messaging_service.dtos.model.TwilioSmsRequest;
import com.rekahdo.messaging_service.services.MessageService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/message/send")
@RequiredArgsConstructor
public class MessageController {

    private final MessageService service;

    @PostMapping(path = "/simple/email", consumes = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.ACCEPTED)
    public void sendSimpleEmail(@Valid @RequestBody SimpleEmailRequest request){
        service.sendSimpleEmail(request);
    }

    @PostMapping(path = "/template/email", consumes = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.ACCEPTED)
    public void sendTemplateEmail(@Valid @RequestBody TemplateEmailRequest request){
        service.sendTemplateEmail(request);
    }

    @PostMapping(path = "/twilio/sms", consumes = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.ACCEPTED)
    public void sendTwilioSMS(@Valid @RequestBody TwilioSmsRequest request){
        service.sendTwilioSMS(request);
    }

}
