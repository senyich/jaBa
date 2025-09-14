import java.util.Scanner;

public class Task2 {
    
    private static int sum;
    private static double average;
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Введите количество элементов массива:");
        int size = scanner.nextInt();
        int[] array = new int[size];
        
        System.out.println("Введите элементы массива:");
        for (int i = 0; i < size; i++) {
            array[i] = scanner.nextInt();
        }
        
        Thread sumThread = new Thread(() -> {
            sum = 0;
            for (int num : array) {
                sum += num;
            }
        });
        
        Thread averageThread = new Thread(() -> {
            int total = 0;
            for (int num : array) {
                total += num;
            }
            average = (double) total / array.length;
        });
        
        sumThread.start();
        averageThread.start();
        
        try {
            sumThread.join();
            averageThread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        System.out.println("Сумма элементов: " + sum);
        System.out.println("Среднее арифметическое: " + average);
        
        scanner.close();
    }
}