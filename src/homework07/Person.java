package homework07;

import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;

public class Person {
    private String name;
    private double money;
    private List<Product> products = new LinkedList<>();

    public Person(String name, double money) {
        if (money < 0) {
            throw new IllegalArgumentException("Деньги не могут быть отрицательными!");
        }

        if (name == null) {
            throw new IllegalArgumentException("Имя не может быть пустым");
        } else if (name.length() < 3) {
            throw new IllegalArgumentException("Имя не может быть короче 3-х символов");
        }

        this.name = name;
        this.money = money;
    }

    @Override
    public String toString() {
        return
            "Покупатель: %s, Денег в кармане: %.2f шекелей".formatted(
                this.name,
                this.money
            );
    }

    public void printData() {
        System.out.println(
            "Покупатель: %s\nДенег в кармане: %.2f шекелей\nПродуктов в сумке: %s на общую сумму %.2f шекелей".formatted(
                this.name,
                this.money,
                this.products.size(),
                this.products.stream().mapToDouble(Product::getPrice).sum()
            )
        );

        if (this.products.size() > 0) {
            System.out.println("Покупки: " + this.products.stream().map(Product::getName).collect(Collectors.joining(", ")));
        } else {
            System.out.println("Ничего не куплено Т_Т");
        }
    }

    /*
     В нашем случае идентичностью объекта можно считать только значение поля name
     остальное - состояние
     */

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || this.getClass() != obj.getClass()) {
            return false;
        }

        Person person = (Person) obj;

        /* по текущем методам мы видимо что name не будет пустым */

        return this.name.equals(person.name);
    }

    public String getName() {
        return name;
    }

    public double getMoney() {
        return money;
    }

    public List<Product> getProducts() {
        return products;
    }

    public void buy(Product product) {
        if (this.money < product.getPrice()) {
            System.out.printf("%s не может позволить себе %s\n".formatted(this.name, product.getName()));
            return;
        }

        if (product.getClass() == DiscountProduct.class) {
            if (((DiscountProduct) product).isDiscounted()) {
                System.out.printf("%s покупает %s со скидкой!!!\n".formatted(this.name, product.getName()));
            } else {
                System.out.printf("%s покупает %s без скидки!!!\n".formatted(this.name, product.getName()));
            }
        } else {
            System.out.printf("%s покупает %s!!!\n".formatted(this.name, product.getName()));
        }

        this.products.add(product);
        this.money -= product.getPrice();
    }

    @Override
    public int hashCode() {
        return this.name.hashCode();
    }
}
