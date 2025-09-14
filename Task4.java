import java.util.Scanner;
import java.io.*;

public class Task4 {
    
    private static int wordCount;
    private static boolean wordFound;
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Введите путь к файлу:");
        String filePath = scanner.nextLine();
        
        System.out.println("Введите слово для поиска:");
        String searchWord = scanner.nextLine();
        
        Thread searchThread = new Thread(() -> {
            try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
                String line;
                wordCount = 0;
                wordFound = false;
                
                while ((line = reader.readLine()) != null) {
                    String[] words = line.split("\\s+");
                    for (String word : words) {
                        if (word.equalsIgnoreCase(searchWord)) {
                            wordCount++;
                            wordFound = true;
                        }
                    }
                }
            } catch (IOException e) {
                System.out.println("Ошибка чтения файла");
            }
        });
        
        searchThread.start();
        
        try {
            searchThread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        if (wordFound) {
            System.out.println("Слово '" + searchWord + "' найдено " + wordCount + " раз(а)");
        } else {
            System.out.println("Слово '" + searchWord + "' не найдено в файле");
        }
        
        scanner.close();
    }
}