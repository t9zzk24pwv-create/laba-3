
package model;

/**
 * Класс промокода.
 * Хранит код и размер скидки.
 */
public class PromoCode {

    private final String code;
    private final double discountPercent;

    public PromoCode(String code, double discountPercent) {
        if (code == null || code.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Код промокода не может быть пустым!"
            );
        }

        this.code = code;

        if (!Double.isFinite(discountPercent)
                || discountPercent < 0
                || discountPercent > 100) {
            this.discountPercent = 0;
        } else {
            this.discountPercent = discountPercent;
        }
    }

    public String getCode() {
        return code;
    }

    public double getDiscountPercent() {
        return discountPercent;
    }
}
