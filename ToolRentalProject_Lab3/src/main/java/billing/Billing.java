package billing;

import model.Tool;
import model.PromoCode;
import service.NotificationService;
import exception.RentalNotFoundException;
import exception.DuplicateRentalException;
import exception.InvalidRentalException;

import java.util.HashMap;
import java.util.Map;


public class Billing {

    private static int totalOrders = 0;
    private static double totalRevenue = 0.0;

    private final NotificationService notificationService;

    private final Map<String, Tool> rentals = new HashMap<>();

    public Billing(NotificationService notificationService) {

        if (notificationService == null) {
            throw new InvalidRentalException(
                    "Сервис уведомлений не указан."
            );
        }

        this.notificationService = notificationService;
    }

   
    public void registerRental(String recipient, Tool tool)
            throws DuplicateRentalException {

        if (recipient == null || recipient.isBlank()) {
            throw new InvalidRentalException(
                    "Получатель не указан."
            );
        }

        if (tool == null) {
            throw new InvalidRentalException(
                    "Инструмент не указан."
            );
        }

        if (rentals.containsKey(recipient)) {
            throw new DuplicateRentalException(
                    "Для получателя " + recipient
                            + " аренда уже зарегистрирована."
            );
        }

        rentals.put(recipient, tool);

        System.out.println(
                "Аренда зарегистрирована для: " + recipient
        );
    }

   
    public void processPaymentByRecipient(String recipient)
            throws RentalNotFoundException {

        if (recipient == null || recipient.isBlank()) {
            throw new InvalidRentalException(
                    "Получатель не указан."
            );
        }

        Tool tool = rentals.get(recipient);

        if (tool == null) {
            throw new RentalNotFoundException(
                    "Аренда для получателя "
                            + recipient + " не найдена."
            );
        }

        double price = tool.calculateFinalPrice();

        completePayment(tool, recipient, price);
    }

    /**
     * Обрабатывает оплату с использованием промокода.
     */
    public void processPayment(
            Tool tool,
            String recipient,
            PromoCode promoCode
    ) {

        if (tool == null || recipient == null || recipient.isBlank()) {
            throw new InvalidRentalException(
                    "Некорректные данные для оплаты."
            );
        }

        double price = tool.calculateFinalPrice(promoCode);

        completePayment(tool, recipient, price);
    }

    /**
     * Обрабатывает оплату без промокода.
     */
    public void processPayment(Tool tool, String recipient) {

        if (tool == null || recipient == null || recipient.isBlank()) {
            throw new InvalidRentalException(
                    "Некорректные данные для оплаты."
            );
        }

        double price = tool.calculateFinalPrice();

        completePayment(tool, recipient, price);
    }

    /**
     * Завершает оплату и отправляет уведомление.
     */
    private void completePayment(
            Tool tool,
            String recipient,
            double price
    ) {

        totalOrders++;
        totalRevenue += price;

        System.out.println("Оплата успешно обработана.");
        System.out.println("Инструмент: " + tool.getName());
        System.out.println("Стоимость аренды: " + price);

        notificationService.sendNotification(
                "Оплата аренды инструмента " + tool.getName()
                        + " успешно выполнена. Сумма: " + price,
                recipient
        );
    }

    public static int getTotalOrders() {
        return totalOrders;
    }

    public static double getTotalRevenue() {
        return totalRevenue;
    }

    public int getRentalCount() {
        return rentals.size();
    }
}