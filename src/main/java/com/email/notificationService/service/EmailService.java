package com.email.notificationService.service;

import com.email.notificationService.bean.EmailDetails;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class EmailService {

    private final JavaMailSender javaMailSender;

    @Value("${spring.mail.username}")
    private String sender;

    public String sendEmail(EmailDetails emailDetails){
        try{
            MimeMessage mimeMessage = javaMailSender.createMimeMessage();
            MimeMessageHelper mailMessage = new MimeMessageHelper(mimeMessage);

            mailMessage.setFrom(new InternetAddress(sender, "Qriocity"));
            mailMessage.setTo(emailDetails.getRecipient());
            mailMessage.setText(emailDetails.getMessage_body());
            mailMessage.setSubject(emailDetails.getSubject());

            javaMailSender.send(mimeMessage);
            return "Email sent successfully!";
        } catch(Exception e){
            return "Failed in sending email!";
        }
    }
}
