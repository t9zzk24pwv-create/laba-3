import billing.Billing;
import exception.DuplicateRentalException;
import exception.RentalNotFoundException;
import service.EmailNotification;
import service.SmsNotification;
import model.CorporateTool;
import model.PromoCode;
import model.UserTool;

public class Main {

    public static void main(String[] args) {

        System.out.println("=== СИСТЕМА АРЕНДЫ ИНСТРУМЕНТОВ ===");

        // Создание промокода.
        PromoCode promo = new PromoCode("SALE20", 20);

        // Создание инструментов.
        UserTool drill = new UserTool(
                "Дрель",
                500,
                "БЫТОВОЙ"
        );

        CorporateTool saw = new CorporateTool(
                "Циркулярная пила",
                800,
                "ПОЛУПРОФИ",
                5
        );

        // Создание сервисов оплаты.
        Billing smsBilling = new Billing(new SmsNotification());
        Billing emailBilling = new Billing(new EmailNotification());

        System.out.println("\n=== 1. ОПЛАТА С ПРОМОКОДОМ ===");

        // Оплата аренды с использованием промокода.
        smsBilling.processPayment(
                drill,
                "+79991234567",
                promo
        );

        System.out.println("\n=== 2. РЕГИСТРАЦИЯ АРЕНДЫ ===");

        try {

            emailBilling.registerRental(
                    "company@example.com",
                    saw
            );

            emailBilling.processPaymentByRecipient(
                    "company@example.com"
            );

        } catch (DuplicateRentalException e) {

            System.out.println(
                    "Ошибка регистрации: " + e.getMessage()
            );

        } catch (RentalNotFoundException e) {

            System.out.println(
                    "Ошибка поиска: " + e.getMessage()
            );

        } finally {

            System.out.println(
                    "Обработка регистрации аренды завершена."
            );
        }

        System.out.println("\n=== 3. ПОИСК НЕСУЩЕСТВУЮЩЕЙ АРЕНДЫ ===");

        try {

            emailBilling.processPaymentByRecipient(
                    "unknown@example.com"
            );

        } catch (RentalNotFoundException e) {

            System.out.println(
                    "Обработано исключение: " + e.getMessage()
            );

        } finally {

            System.out.println(
                    "Проверка поиска завершена."
            );
        }

        System.out.println("\n=== 4. ИТОГОВАЯ СТАТИСТИКА ===");

        System.out.println(
                "Количество оплаченных заказов: "
                        + Billing.getTotalOrders()
        );

        System.out.println(
                "Общая выручка: "
                        + Billing.getTotalRevenue()
        );

        System.out.println(
                "Количество зарегистрированных аренд компании: "
                        + emailBilling.getRentalCount()
        );

        System.out.println("\n=== РАБОТА ПРОГРАММЫ ЗАВЕРШЕНА ===");
    }
}