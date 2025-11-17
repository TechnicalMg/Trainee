package com.restcontroller.creatingAPIs.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendOtpEmail(String toEmail, String otp) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(toEmail);
        message.setSubject("Your OTP Code");
        message.setText("Your One-Time Password (OTP) is: " + otp + "\n\nUse this to reset your password.\n This OTP will Expire in 5 Minutes");
        message.setFrom("portfolioafzal@gmail.com"); // must match spring.mail.username

        mailSender.send(message);
        System.out.println("✅ OTP Email sent successfully to " + toEmail);
    }
}
