import java.util.Scanner;
import java.io.*;

public class Task3 {
    
    private static int evenCount;
    private static int oddCount;
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Введите путь к файлу:");
        String filePath = scanner.nextLine();
        
        int[] numbers = readNumbersFromFile(filePath);
        if (numbers == null) {
            System.out.println("Ошибка чтения файла");
            return;
        }
        
        Thread evenThread = new Thread(() -> {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter("even_numbers.txt"))) {
                for (int num : numbers) {
                    if (num % 2 == 0) {
                        writer.write(num + "\n");
                        evenCount++;
                    }
                }
            } catch (IOException e) {
                System.out.println("Ошибка записи файла с четными числами");
            }
        });
        
        Thread oddThread = new Thread(() -> {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter("odd_numbers.txt"))) {
                for (int num : numbers) {
                    if (num % 2 != 0) {
                        writer.write(num + "\n");
                        oddCount++;
                    }
                }
            } catch (IOException e) {
                System.out.println("Ошибка записи файла с нечетными числами");
            }
        });
        
        evenThread.start();
        oddThread.start();
        
        try {
            evenThread.join();
            oddThread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        System.out.println("Количество четных чисел: " + evenCount);
        System.out.println("Количество нечетных чисел: " + oddCount);
        System.out.println("Четные числа сохранены в even_numbers.txt");
        System.out.println("Нечетные числа сохранены в odd_numbers.txt");
        
        scanner.close();
    }
    
    private static int[] readNumbersFromFile(String filePath) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            StringBuilder content = new StringBuilder();
            
            while ((line = reader.readLine()) != null) {
                content.append(line).append(" ");
            }
            
            String[] numberStrings = content.toString().split("\\s+");
            int[] numbers = new int[numberStrings.length];
            
            for (int i = 0; i < numberStrings.length; i++) {
                numbers[i] = Integer.parseInt(numberStrings[i]);
            }
            
            return numbers;
            
        } catch (IOException | NumberFormatException e) {
            return null;
        }
    }
}
