package com.satya.emailsending.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.satya.emailsending.models.EmailMessageRequest;
import com.satya.emailsending.models.EmailResponse;

@Service
public class EmailSenderService {

    @Autowired
    private JavaMailSender mailSender;

    @Value("${email.sender}")
    private String senderMail;

    public EmailResponse sendEmail(EmailMessageRequest emailMessageRequest) {
        
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(senderMail);
            message.setTo(emailMessageRequest.getTo());
            message.setSubject(emailMessageRequest.getSubject());
            message.setText(emailMessageRequest.getBody());

            mailSender.send(message);
            System.out.println("📤 Email sent successfully to: " + emailMessageRequest.getTo());

            return new EmailResponse(
                    senderMail,
                    emailMessageRequest.getTo(),
                    emailMessageRequest.getSubject(),
                    emailMessageRequest.getBody()
                    );
              
    }

    
    
    public void sendEmailToSender(String to, String subject, String body) {
        try {
            SimpleMailMessage mailMessage = new SimpleMailMessage();
            mailMessage.setFrom(senderMail);
            mailMessage.setTo(to);
            mailMessage.setSubject(subject);
            mailMessage.setText(body);

            mailSender.send(mailMessage);
            System.out.println("📧 Email successfully sent from queue to: " + to);
        } catch (Exception e) {
            System.err.println("❌ Failed to send email to " + to + ": " + e.getMessage());
            e.printStackTrace();
        }
    }

}
