package com.controller.xtireproject.service;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final JavaMailSender mailSender;

    public void sendEmail(String email, String name, String joiningAs) {

        SimpleMailMessage message = new SimpleMailMessage();

        message.setTo(email);
        message.setSubject("Welcome to XTRIE!");
        message.setCc("chunchutejaswini272002@gmail.com");

        message.setText(
                "Hi " + name + ",\n\n" +
                        "Thank you for joining XTRIE as a " + joiningAs +
                        ". We have received your details.\n\n" +
                        "Regards,\nXTRIE Team"
        );

        mailSender.send(message);
    }
}

