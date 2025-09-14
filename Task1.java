import java.util.Scanner;

public class Task1 {
    
    private static int maxValue;
    private static int minValue;
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Введите количество элементов массива:");
        int size = scanner.nextInt();
        int[] array = new int[size];
        
        System.out.println("Введите элементы массива:");
        for (int i = 0; i < size; i++) {
            array[i] = scanner.nextInt();
        }
        
        Thread maxThread = new Thread(() -> {
            maxValue = array[0];
            for (int i = 1; i < array.length; i++) {
                if (array[i] > maxValue) {
                    maxValue = array[i];
                }
            }
        });
        
        Thread minThread = new Thread(() -> {
            minValue = array[0];
            for (int i = 1; i < array.length; i++) {
                if (array[i] < minValue) {
                    minValue = array[i];
                }
            }
        });
        
        maxThread.start();
        minThread.start();
        
        try {
            maxThread.join();
            minThread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        System.out.println("Максимальное значение: " + maxValue);
        System.out.println("Минимальное значение: " + minValue);
        
        scanner.close();
    }
}