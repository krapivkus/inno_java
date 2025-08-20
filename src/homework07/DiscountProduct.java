package homework07;

import java.time.LocalDateTime;
import java.util.concurrent.ThreadLocalRandom;
import java.time.temporal.ChronoUnit;

public class DiscountProduct extends Product{
    private float discount;
    private LocalDateTime discountUntil;

    public DiscountProduct(String name, int price, float discount, LocalDateTime discountUntil) {
        super(name, price);

        if (discount <= 0 || discount >= 100) {
            throw new IllegalArgumentException("Скидка должна быть в диапазоне (0, 100)");
        }

        this.discount = discount;
        this.discountUntil = discountUntil;
    }

    public DiscountProduct(String name, int price) {
        this(
            name,
            price,
            ThreadLocalRandom.current().nextFloat(1, 100),
            LocalDateTime.now().plusDays(ThreadLocalRandom.current().nextBoolean() ? 1 : -1)
        );
    }

    @Override
    public double getPrice() {
        if (LocalDateTime.now().isBefore(this.discountUntil)) {
            return this.price - this.price * this.discount / 100f;
        } else  {
            return this.price;
        }
    }

    public boolean isDiscounted() {
        return LocalDateTime.now().isBefore(this.discountUntil);
    }

    @Override
    public String toString() {
        return "Продукт: %s, Цена: %.2f шекелей, Скидка: %.2f%%".formatted(this.name, this.price, this.discount);
    }
}
