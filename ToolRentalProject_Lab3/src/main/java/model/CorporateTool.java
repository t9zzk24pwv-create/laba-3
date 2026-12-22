
package model;

/**
 * Класс инструмента для корпоративного клиента.
 */
public class CorporateTool extends Tool {

    private int activeToolsCount;

    public CorporateTool(
            String name,
            double basePrice,
            String tariff,
            int activeToolsCount) {

        super(name, basePrice, tariff);

        if (activeToolsCount < 1) {
            System.out.println(
                "Предупреждение: количество инструментов должно быть не меньше 1. Установлено 1."
            );
            this.activeToolsCount = 1;
        } else {
            this.activeToolsCount = activeToolsCount;
        }
    }

    @Override
    public double calculateBillingPrice() {
        double price = getBasePrice()
                * getTariffModifier()
                * activeToolsCount;

        return Math.round(price * 100.0) / 100.0;
    }

    public int getActiveToolsCount() {
        return activeToolsCount;
    }
}

