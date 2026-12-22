package service;

import exception.InvalidEmailException;

/**
 * Класс для отправки уведомлений по электронной почте.
 */
public class EmailNotification implements NotificationService {

    @Override
    public void sendNotification(String message, String recipient) {

        if (recipient == null || !recipient.contains("@")) {
            throw new InvalidEmailException(
                    "Указан некорректный адрес электронной почты: "
                            + recipient
            );
        }

        System.out.println("Отправка Email на адрес: " + recipient);
        System.out.println("Сообщение: " + message);
    }
}