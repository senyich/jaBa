import java.util.*;
import java.util.stream.*;

public class Task1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        
        List<Integer> numbers = IntStream.range(0, 20)
            .map(i -> random.nextInt(10))
            .boxed()
            .collect(Collectors.toList());
        
        System.out.println("Сгенерированные числа: " + numbers);
        
        long evenCount = numbers.stream()
            .filter(n -> n % 2 == 0)
            .count();
        
        long oddCount = numbers.stream()
            .filter(n -> n % 2 != 0)
            .count();
        
        long zeroCount = numbers.stream()
            .filter(n -> n == 0)
            .count();
        
        System.out.println("Введите число для поиска:");
        int target = scanner.nextInt();
        
        long targetCount = numbers.stream()
            .filter(n -> n == target)
            .count();
        
        System.out.println("Четных чисел: " + evenCount);
        System.out.println("Нечетных чисел: " + oddCount);
        System.out.println("Равных 0: " + zeroCount);
        System.out.println("Равных " + target + ": " + targetCount);
        
        scanner.close();
    }
}