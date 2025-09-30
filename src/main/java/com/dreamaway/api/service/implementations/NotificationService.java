package com.dreamaway.api.service.implementations;

import com.dreamaway.api.enums.NotificationType;
import com.dreamaway.api.service.interfaces.INotificationService;
import jakarta.mail.internet.MimeMessage;
import lombok.extern.slf4j.Slf4j;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import java.util.Map;

@Slf4j
@Service
public class NotificationService implements INotificationService {

    private final JavaMailSender mailSender;
    private final TemplateEngine templateEngine;

    public NotificationService(JavaMailSender mailSender, TemplateEngine templateEngine) {
        this.mailSender = mailSender;
        this.templateEngine = templateEngine;
    }

    @Override
    public NotificationType getNotificationType() {
        return NotificationType.EMAIL;
    }

    @Override
    public void sendNotification(String to, String subject, String templateName, Map<String, Object> variables) {
        try {
            MimeMessage mimeMessage = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, "UTF-8");
            Context context = new Context();
            context.setVariables(variables);
            helper.setFrom("no-reply@dreamaway.com","Dream Away");
            helper.setTo(to);
            helper.setSubject(subject);
            String htmlContent = templateEngine.process("email/" + templateName + ".html", context);
            helper.setText(htmlContent, true);
            mailSender.send(mimeMessage);
        } catch (Exception e) {
            log.error("Error sending email to {} with subject {}", to, subject, e);
        }
    }
}
