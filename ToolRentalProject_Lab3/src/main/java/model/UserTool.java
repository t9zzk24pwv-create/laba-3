
package model;

/**
 * Класс инструмента для индивидуального клиента.
 */
public class UserTool extends Tool {

    public UserTool(String name, double basePrice, String tariff) {
        super(name, basePrice, tariff);
    }

    @Override
    public double calculateBillingPrice() {
        double price = getBasePrice() * getTariffModifier();

        return Math.round(price * 100.0) / 100.0;
    }
}

