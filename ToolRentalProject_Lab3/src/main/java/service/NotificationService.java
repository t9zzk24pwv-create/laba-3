package service;

/**
 * Интерфейс для отправки уведомлений.
 */
public interface NotificationService {

    void sendNotification(String message, String recipient);
}