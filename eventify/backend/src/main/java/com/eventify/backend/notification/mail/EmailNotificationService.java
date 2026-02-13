package com.eventify.backend.notification.mail;

public interface EmailNotificationService {

    void notify(String email, String subject, String text);
}
