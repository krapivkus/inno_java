package homework011Addition.model;

import java.util.Objects;

public class Car {
    private String number;
    private String model;
    private String colour;
    private int kilometrage;
    private float price;

    public Car(String number, String model, String colour, int kilometrage, float price) {
        this.number = number;
        this.model = model;
        this.colour = colour;
        this.kilometrage = kilometrage;
        this.price = price;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getColour() {
        return colour;
    }

    public void setColour(String colour) {
        this.colour = colour;
    }

    public int getKilometrage() {
        return kilometrage;
    }

    public void setKilometrage(int kilometrage) {
        this.kilometrage = kilometrage;
    }

    public float getPrice() {
        return price;
    }

    public void setPrice(float price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Car{" +
            "number='" + number + '\'' +
            ", model='" + model + '\'' +
            ", colour='" + colour + '\'' +
            ", kilometrage=" + kilometrage +
            ", price=" + price +
            '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Car)) return false;
        return Objects.equals(this.number, ((Car) o).number);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.number);
    }
}
