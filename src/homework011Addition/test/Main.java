package homework011Addition.test;

import homework011Addition.model.Car;
import homework011Addition.repository.CarsRepository;
import homework011Addition.repository.CarsRepositoryImpl;
import org.w3c.dom.ls.LSOutput;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintStream;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        CarsRepository rep = new CarsRepositoryImpl();

        PrintStream out = new PrintStream("src/homework011Addition/data/out.txt");
        System.setOut(out);
        Scanner scanner = new Scanner(new File("src/homework011Addition/data/cars.txt"));

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            rep.addCar(line);
        }

        scanner.close();

        System.out.println("Все машины:");
        rep.printCars();

        System.out.println(
            "\nНомера с заданным цветом или пробегом:\n" +
            rep.getCars().values().stream().filter(car ->
                (car.getColour().equals("Black")) ||
                (car.getKilometrage() == 0)
            ).map(Car::getNumber).collect(Collectors.joining(", "))
        );

        // ошибка в примере, моделей только две
        System.out.println(
            "\nУникальные модели в ценовом диапазоне:\n" +
            rep.getCars().values().stream().filter(car ->
                (car.getPrice() >= 700_000) && (car.getPrice() <= 800_000)
            ).map(Car::getModel).distinct().count()
        );

        System.out.println(
            "\nЦвет автомобиля с минимальной стоимостью:\n" +
            rep.getCars().values().stream()
                .min(Comparator.comparing(Car::getPrice))
                .map(Car::getColour).orElse("Не найдено")
        );

        System.out.println(
            "\nСредняя стоимость модели:\n" +
            rep.getCars().values().stream()
                .filter(car -> car.getModel().equals("Toyota"))
                .mapToDouble(Car::getPrice).average().orElse(0)
        );

        System.out.println(
            "\nСредняя стоимость модели:\n" +
                rep.getCars().values().stream()
                    .filter(car -> car.getModel().equals("Volvo"))
                    .mapToDouble(Car::getPrice).average().orElse(0)
        );

        out.close();
    }
}
