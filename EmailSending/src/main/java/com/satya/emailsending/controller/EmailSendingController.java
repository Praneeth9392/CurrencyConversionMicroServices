package com.satya.emailsending.controller;

import java.net.ResponseCache;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.satya.emailsending.models.EmailMessageRequest;
import com.satya.emailsending.models.EmailResponse;
import com.satya.emailsending.service.EmailSenderService;

@RestController
public class EmailSendingController {
	
	@Autowired
	EmailSenderService emailSenderService;
	
	@PostMapping("/api/vi/send/email")
	public ResponseEntity<EmailResponse> sendEmail(@RequestBody EmailMessageRequest emailMessageRequest){
		   
		EmailResponse response =    emailSenderService.sendEmail(emailMessageRequest);
		
		return ResponseEntity.status(HttpStatus.OK)
				             .header("email", "send successfully")
				             .body(response);
	}

}
