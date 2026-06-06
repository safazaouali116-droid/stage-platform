package com.stage.platform.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;
import jakarta.mail.internet.MimeMessage;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    @Autowired
    private TemplateEngine templateEngine;

    public void sendEmail(String to, String subject, String templateName, Context context) {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

            helper.setTo(to);
            helper.setSubject(subject);
            helper.setFrom("noreply@stageplatform.com");

            String htmlContent = templateEngine.process(templateName, context);
            helper.setText(htmlContent, true);

            mailSender.send(message);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void sendAccountCreationEmail(String to, String name) {
        Context context = new Context();
        context.setVariable("name", name);
        sendEmail(to, "Bienvenue sur la Plateforme de Stages", "email/welcome", context);
    }

    public void sendApplicationStatusEmail(String to, String studentName, String offerTitle, String status) {
        Context context = new Context();
        context.setVariable("studentName", studentName);
        context.setVariable("offerTitle", offerTitle);
        context.setVariable("status", status);
        sendEmail(to, "Mise à jour de votre candidature", "email/application-status", context);
    }
}