
package model;

/**
 * Класс аккумуляторной батареи.
 * Хранит название и стоимость батареи.
 */
public class Battery {

    private String name;
    private double cost;

    public Battery(String name, double cost) {
        setName(name);
        setCost(cost);
    }

    public String getName() {
        return name;
    }

    public double getCost() {
        return cost;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Название батареи не может быть пустым!"
            );
        }

        this.name = name;
    }

    public void setCost(double cost) {
        if (!Double.isFinite(cost) || cost < 0) {
            throw new IllegalArgumentException(
                "Стоимость батареи должна быть неотрицательным числом!"
            );
        }

        this.cost = cost;
    }
}

