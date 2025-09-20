package homework011Addition.repository;

import homework011Addition.model.Car;

import java.util.HashMap;
import java.util.Map;

public class CarsRepositoryImpl implements CarsRepository {
    private final Map<String, Car> cars = new HashMap<>();

    @Override
    public void addCar(Car car) {
        this.cars.put(car.getNumber(), car);
    }

    @Override
    public void addCar(String valuesString) {
        String[] values = valuesString.split("\\|");

        if (values.length != 5) {
            throw new IllegalArgumentException("Недопустимое количество переданных аргументов");
        }

        try {
            this.addCar(
                new Car(values[0], values[1], values[2], Integer.parseInt(values[3]), Float.parseFloat(values[4]))
            );
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Недопустимые аргументы");
        }
    }

    @Override
    public boolean deleteCar(Car car) {
        return this.cars.remove(car.getNumber()) != null;
    }

    @Override
    public boolean deleteCar(String number) {
        return this.cars.remove(number) != null;
    }

    @Override
    public void printCars() {
        for (Car car : this.cars.values()) {
            System.out.println(car);
        }
    }

    @Override
    public Map<String, Car> getCars() {
        return this.cars;
    }
}
