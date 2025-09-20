package homework011Addition.repository;

import homework011Addition.model.Car;

import java.util.Map;

public interface CarsRepository {
    void addCar(Car car);
    void addCar(String values);
    boolean deleteCar(Car car);
    boolean deleteCar(String number);

    void printCars();
    Map<String, Car> getCars();
}
