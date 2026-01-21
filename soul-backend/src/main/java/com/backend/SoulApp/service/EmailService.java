package com.backend.SoulApp.service;

import com.backend.SoulApp.model.ScheduledEmail;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

@Service
public class EmailService {
    private final JavaMailSender javaMailSender;

    public EmailService(JavaMailSender javaMailSender){
        this.javaMailSender = javaMailSender;
    }

    public void sendEmail(ScheduledEmail email){
        try{
            MimeMessage message = javaMailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message , true);

            helper.setFrom(new InternetAddress(email.getFromEmail()));
            helper.setTo(email.getToEmail());
            helper.setSubject(email.getSubject());
            helper.setText(email.getBody(),true);

            javaMailSender.send(message);

            System.out.println("Email Sent to "+email.getToEmail()+" from "+email.getFromEmail());

        } catch (MessagingException e) {
            throw new RuntimeException(e);
        }
    }

}
