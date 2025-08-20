package homework07;

public class Product {
    protected String name;
    protected double price;

    public Product(String name, double price) {
        if (price < 0) {
            throw new IllegalArgumentException("Цена не может быть отрицательной");
        }

        if (name == null) {
            throw new IllegalArgumentException("Название не может быть пустым");
        }

        if (name.length() < 3) {
            throw new IllegalArgumentException("Название не может быть короче 3-х символов");
        }

        this.name = name;
        this.price = price;
    }

    public String getName() {return name;}
    public double getPrice() {return price;}

    @Override
    public String toString() {
        return "Продукт: %s, Цена: %.2f шекелей".formatted(name, price);
    }
}
