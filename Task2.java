import java.util.*;
import java.util.stream.*;

public class Task2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        List<String> cities = Arrays.asList(
            "Москва", "Санкт-Петербург", "Новосибирск", "Екатеринбург", 
            "Казань", "Нижний Новгород", "Челябинск", "Самара", 
            "Омск", "Ростов-на-Дону", "Уфа", "Красноярск", 
            "Москва", "Пермь", "Воронеж", "Волгоград", "Москва"
        );
        
        System.out.println("Все города:");
        cities.forEach(System.out::println);
        
        System.out.println("\nГорода с названием длиннее 6 символов:");
        cities.stream()
            .filter(city -> city.length() > 6)
            .forEach(System.out::println);
        
        System.out.println("\nВведите город для поиска:");
        String searchCity = scanner.nextLine();
        
        long cityCount = cities.stream()
            .filter(city -> city.equalsIgnoreCase(searchCity))
            .count();
        
        System.out.println("Город '" + searchCity + "' встречается " + cityCount + " раз(а)");
        
        System.out.println("\nВведите букву для поиска городов:");
        char letter = scanner.nextLine().charAt(0);
        
        System.out.println("Города начинающиеся на '" + letter + "':");
        cities.stream()
            .filter(city -> !city.isEmpty() && Character.toLowerCase(city.charAt(0)) == Character.toLowerCase(letter))
            .forEach(System.out::println);
        
        scanner.close();
    }
}