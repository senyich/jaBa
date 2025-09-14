import java.util.*;

class TV {
    private String model;
    private int year;
    private double price;
    private double diagonal;
    private String manufacturer;
    
    public TV(String model, int year, double price, double diagonal, String manufacturer) {
        this.model = model;
        this.year = year;
        this.price = price;
        this.diagonal = diagonal;
        this.manufacturer = manufacturer;
    }
    
    public String getModel() { return model; }
    public int getYear() { return year; }
    public double getPrice() { return price; }
    public double getDiagonal() { return diagonal; }
    public String getManufacturer() { return manufacturer; }
    
    @Override
    public String toString() {
        return manufacturer + " " + model + " (" + year + "), " + diagonal + "\", " + price + " руб.";
    }
}

public class Task4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int currentYear = 2024;
        
        List<TV> tvs = Arrays.asList(
            new TV("UE55BU8000", 2024, 49999, 55.0, "Samsung"),
            new TV("X90L", 2023, 89999, 65.0, "Sony"),
            new TV("NanoCell", 2022, 34999, 43.0, "LG"),
            new TV("The Frame", 2024, 79999, 55.0, "Samsung"),
            new TV("OLED707", 2023, 129999, 77.0, "Philips"),
            new TV("UHD", 2024, 29999, 50.0, "Xiaomi"),
            new TV("QNED", 2022, 59999, 65.0, "LG")
        );
        
        System.out.println("Все телевизоры:");
        tvs.forEach(System.out::println);
        
        System.out.println("\nВведите диагональ для поиска:");
        double diagonal = scanner.nextDouble();
        System.out.println("Телевизоры с диагональю " + diagonal + "\":");
        tvs.stream()
            .filter(tv -> tv.getDiagonal() == diagonal)
            .forEach(System.out::println);
        
        scanner.nextLine();
        System.out.println("\nВведите производителя:");
        String manufacturer = scanner.nextLine();
        System.out.println("Телевизоры производителя '" + manufacturer + "':");
        tvs.stream()
            .filter(tv -> tv.getManufacturer().equalsIgnoreCase(manufacturer))
            .forEach(System.out::println);
        
        System.out.println("\nТелевизоры текущего года (" + currentYear + "):");
        tvs.stream()
            .filter(tv -> tv.getYear() == currentYear)
            .forEach(System.out::println);
        
        System.out.println("\nВведите минимальную цену:");
        double minPrice = scanner.nextDouble();
        System.out.println("Телевизоры дороже " + minPrice + " руб.:");
        tvs.stream()
            .filter(tv -> tv.getPrice() > minPrice)
            .forEach(System.out::println);
        
        System.out.println("\nТелевизоры отсортированные по цене (по возрастанию):");
        tvs.stream()
            .sorted(Comparator.comparingDouble(TV::getPrice))
            .forEach(System.out::println);
        
        System.out.println("\nТелевизоры отсортированные по цене (по убыванию):");
        tvs.stream()
            .sorted(Comparator.comparingDouble(TV::getPrice).reversed())
            .forEach(System.out::println);
        
        System.out.println("\nТелевизоры отсортированные по диагонали (по возрастанию):");
        tvs.stream()
            .sorted(Comparator.comparingDouble(TV::getDiagonal))
            .forEach(System.out::println);
        
        System.out.println("\nТелевизоры отсортированные по диагонали (по убыванию):");
        tvs.stream()
            .sorted(Comparator.comparingDouble(TV::getDiagonal).reversed())
            .forEach(System.out::println);
        
        scanner.close();
    }
}