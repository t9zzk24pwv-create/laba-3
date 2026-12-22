
package service;

/**
 * Класс для отправки уведомлений по SMS.
 */
public class SmsNotification implements NotificationService {

    @Override
    public void sendNotification(String message, String recipient) {

        System.out.println("\n=== ПРОВЕРКА НОМЕРА ТЕЛЕФОНА ===");

        if (recipient == null || recipient.isBlank()) {
            System.out.println("Ошибка: номер телефона не указан.");
            return;
        }

        // Проверка формата номера телефона.
        if (!recipient.matches("^(\\+7|8)\\d{10}$")) {
            System.out.println("Ошибка: некорректный номер телефона!");
            System.out.println("Номер должен начинаться с +7 или 8 и содержать 10 цифр после кода.");
            return;
        }

        System.out.println("Номер телефона корректен: " + recipient);
        System.out.println("Проверка телефона пройдена успешно.");

        System.out.println("\nОтправка SMS на номер: " + recipient);
        System.out.println("Сообщение: " + message);
    }
}
