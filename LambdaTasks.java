import java.time.*;
import java.util.function.*;

public class LambdaTasks {
    public static void main(String[] args) {

        System.out.println("=== Задание 1 ===");
        ThreeIntOperation sumThree = (a, b, c) -> a + b + c;
        ThreeIntOperation multiplyThree = (a, b, c) -> a * b * c;
        TimeSupplier currentTime = () -> LocalTime.now().toString();
        TimeSupplier currentDate = () -> LocalDate.now().toString();
        
        System.out.println("Сумма 2+3+4 = " + sumThree.operate(2, 3, 4));
        System.out.println("Произведение 2*3*4 = " + multiplyThree.operate(2, 3, 4));
        System.out.println("Текущее время: " + currentTime.get());
        System.out.println("Текущая дата: " + currentDate.get());



        System.out.println("\n=== Задание 2 ===");
        TwoNumberOperation maxTwo = (a, b) -> a > b ? a : b;
        TwoNumberOperation minTwo = (a, b) -> a < b ? a : b;
        
        IntFunction<Long> factorial = n -> {
            long result = 1;
            for (int i = 2; i <= n; i++) {
                result *= i;
            }
            return result;
        };
        
        IntPredicate isPrime = n -> {
            if (n < 2) return false;
            for (int i = 2; i <= Math.sqrt(n); i++) {
                if (n % i == 0) return false;
            }
            return true;
        };
        
        System.out.println("Максимум из 5 и 3: " + maxTwo.operate(5, 3));
        System.out.println("Минимум из 5 и 3: " + minTwo.operate(5, 3));
        System.out.println("Факториал 5: " + factorial.apply(5));
        System.out.println("7 простое? " + isPrime.test(7));
        System.out.println("9 простое? " + isPrime.test(9));

        System.out.println("\n=== Задание 3 ===");
        ThreeNumberOperation<Integer> maxThree = (a, b, c) -> Math.max(a, Math.max(b, c));
        ThreeNumberOperation<Integer> minThree = (a, b, c) -> Math.min(a, Math.min(b, c));
        
        System.out.println("Максимум из 1, 5, 3: " + maxThree.operate(1, 5, 3));
        System.out.println("Минимум из 1, 5, 3: " + minThree.operate(1, 5, 3));



        System.out.println("\n=== Задание 4 ===");
        int[] numbers = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        
        int evenSum = sumWithCondition(numbers, n -> n % 2 == 0);
        int oddSum = sumWithCondition(numbers, n -> n % 2 != 0);
        int rangeSum = sumWithCondition(numbers, n -> n >= 3 && n <= 7);
        int multipleSum = sumWithCondition(numbers, n -> n % 3 == 0);
        
        System.out.println("Сумма четных: " + evenSum);
        System.out.println("Сумма нечетных: " + oddSum);
        System.out.println("Сумма в диапазоне 3-7: " + rangeSum);
        System.out.println("Сумма кратных 3: " + multipleSum);
    }

    interface ThreeIntOperation {
        int operate(int a, int b, int c);
    }

    interface TimeSupplier {
        String get();
    }

    interface TwoNumberOperation {
        int operate(int a, int b);
    }

    interface ThreeNumberOperation<T> {
        T operate(T a, T b, T c);
    }

    public static int sumWithCondition(int[] array, IntPredicate condition) {
        int sum = 0;
        for (int num : array) {
            if (condition.test(num)) {
                sum += num;
            }
        }
        return sum;
    }
}