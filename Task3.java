import java.util.*;
import java.util.stream.*;

class Car {
    private String name;
    private int year;
    private double price;
    private String color;
    private double engineVolume;
    
    public Car(String name, int year, double price, String color, double engineVolume) {
        this.name = name;
        this.year = year;
        this.price = price;
        this.color = color;
        this.engineVolume = engineVolume;
    }
    
    public String getName() { return name; }
    public int getYear() { return year; }
    public double getPrice() { return price; }
    public String getColor() { return color; }
    public double getEngineVolume() { return engineVolume; }
    
    @Override
    public String toString() {
        return name + " (" + year + "), " + color + ", " + engineVolume + "л, " + price + " руб.";
    }
}

public class Task3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        List<Car> cars = Arrays.asList(
            new Car("Toyota Camry", 2020, 2500000, "черный", 2.5),
            new Car("Honda Civic", 2018, 1800000, "белый", 1.8),
            new Car("BMW X5", 2022, 5500000, "синий", 3.0),
            new Car("Lada Vesta", 2019, 900000, "красный", 1.6),
            new Car("Kia Rio", 2021, 1500000, "белый", 1.6),
            new Car("Mercedes E-Class", 2020, 4200000, "черный", 2.0),
            new Car("Volkswagen Polo", 2017, 1100000, "серый", 1.4)
        );
        
        System.out.println("Все автомобили:");
        cars.forEach(System.out::println);
        
        System.out.println("\nВведите цвет для поиска:");
        String color = scanner.nextLine();
        System.out.println("Автомобили цвета '" + color + "':");
        cars.stream()
            .filter(car -> car.getColor().equalsIgnoreCase(color))
            .forEach(System.out::println);
        
        System.out.println("\nВведите объем двигателя:");
        double volume = scanner.nextDouble();
        System.out.println("Автомобили с объемом " + volume + "л:");
        cars.stream()
            .filter(car -> car.getEngineVolume() == volume)
            .forEach(System.out::println);
        
        System.out.println("\nВведите минимальную цену:");
        double minPrice = scanner.nextDouble();
        System.out.println("Автомобили дороже " + minPrice + " руб.:");
        cars.stream()
            .filter(car -> car.getPrice() > minPrice)
            .forEach(System.out::println);
        
        System.out.println("\nВведите начальный год диапазона:");
        int startYear = scanner.nextInt();
        System.out.println("Введите конечный год диапазона:");
        int endYear = scanner.nextInt();
        System.out.println("Автомобили с " + startYear + " по " + endYear + " год:");
        cars.stream()
            .filter(car -> car.getYear() >= startYear && car.getYear() <= endYear)
            .forEach(System.out::println);
        
        scanner.close();
    }
}