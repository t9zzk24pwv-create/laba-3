
package model;

import java.util.ArrayList;
import java.util.List;

/**
 * Абстрактный класс строительного инструмента.
 */
public abstract class Tool {

    private final String name;
    private final double basePrice;
    private final String tariff;

    private Battery appliedBattery = null;
    private int appliedBatteryCount = 0;

    // Список применённых промокодов
    private final List<PromoCode> appliedPromos = new ArrayList<>();

    public Tool(String name, double basePrice, String tariff) {

        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Название инструмента не может быть пустым!"
            );
        }

        this.name = name;

        if (!Double.isFinite(basePrice) || basePrice <= 0) {
            System.out.println(
                "Предупреждение: некорректная цена. Установлена цена 100 руб."
            );
            this.basePrice = 100.0;
        } else {
            this.basePrice = basePrice;
        }

        if (tariff == null || tariff.trim().isEmpty()) {
            System.out.println(
                "Предупреждение: тариф не указан. Установлен бытовой тариф."
            );
            this.tariff = "БЫТОВОЙ";
        } else {
            this.tariff = tariff.trim().toUpperCase();
        }
    }

    public abstract double calculateBillingPrice();

    /**
     * Добавляет промокод в список.
     */
    public void addPromo(PromoCode promo) {
        if (promo == null) {
            throw new IllegalArgumentException(
                "Промокод не может быть null!"
            );
        }

        appliedPromos.add(promo);
    }

    /**
     * Применяет все добавленные промокоды к стоимости.
     */
    private double applyPromos(double price) {
        for (PromoCode promo : appliedPromos) {
            double discount = promo.getDiscountPercent();
            price = price * (1 - discount / 100.0);
        }

        return price;
    }

    /**
     * Расчёт стоимости с одним дополнительным промокодом.
     */
    public double calculateBillingPrice(PromoCode promoCode) {

        double price = applyPromos(calculateBillingPrice());

        if (promoCode != null) {
            double discount = promoCode.getDiscountPercent();
            price = price * (1 - discount / 100.0);
        }

        return Math.round(price * 100.0) / 100.0;
    }

    protected double getTariffModifier() {
        return switch (tariff) {
            case "БЫТОВОЙ" -> 1.0;
            case "ПОЛУПРОФИ" -> 1.40;
            case "ПРОФЕССИОНАЛЬНЫЙ" -> 1.90;
            default -> {
                System.out.println(
                    "ВНИМАНИЕ: неизвестный тариф '" + tariff
                    + "'. Администратору необходимо проверить настройки!"
                );
                yield 1.0;
            }
        };
    }

    public double calculateFinalPrice() {
        appliedBattery = null;
        appliedBatteryCount = 0;

        double price = applyPromos(calculateBillingPrice());

        return Math.round(price * 100.0) / 100.0;
    }

    public double calculateFinalPrice(PromoCode promoCode) {
        appliedBattery = null;
        appliedBatteryCount = 0;

        return calculateBillingPrice(promoCode);
    }

    public double calculateFinalPrice(Battery battery, int count) {

        if (battery == null) {
            throw new IllegalArgumentException(
                "Батарея не может отсутствовать!"
            );
        }

        if (count < 1 || count > 2) {
            throw new IllegalArgumentException(
                "Можно подключить только 1 или 2 батареи!"
            );
        }

        appliedBattery = battery;
        appliedBatteryCount = count;

        double price = applyPromos(calculateBillingPrice())
                + battery.getCost() * count;

        return Math.round(price * 100.0) / 100.0;
    }

    public double calculateFinalPrice(
            Battery battery,
            int count,
            PromoCode promoCode) {

        if (battery == null) {
            throw new IllegalArgumentException(
                "Батарея не может отсутствовать!"
            );
        }

        if (count < 1 || count > 2) {
            throw new IllegalArgumentException(
                "Можно подключить только 1 или 2 батареи!"
            );
        }

        appliedBattery = battery;
        appliedBatteryCount = count;

        double price = calculateBillingPrice(promoCode)
                + battery.getCost() * count;

        return Math.round(price * 100.0) / 100.0;
    }

    public String getName() {
        return name;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public String getTariff() {
        return tariff;
    }

    public Battery getAppliedBattery() {
        return appliedBattery;
    }

    public int getAppliedBatteryCount() {
        return appliedBatteryCount;
    }
}
