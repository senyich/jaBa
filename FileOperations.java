import java.io.*;
import java.util.*;
import java.util.regex.*;

public class FileOperations {
    
    public static void readFile(String filePath) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Ошибка при чтении файла: " + e.getMessage());
        }
    }
    
    public static void readFilePaginated(String filePath) {
        Scanner scanner = new Scanner(System.in);
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            int lineCount = 0;
            
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
                lineCount++;
                
                if (lineCount % 20 == 0) {
                    System.out.println("\n--- Нажмите Enter для продолжения ---");
                    scanner.nextLine();
                }
            }
        } catch (IOException e) {
            System.out.println("Ошибка при чтении файла: " + e.getMessage());
        }
    }
    
    public static int countWordOccurrences(String filePath, String searchWord) {
        int count = 0;
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] words = line.split("\\s+");
                for (String word : words) {
                    if (word.equalsIgnoreCase(searchWord)) {
                        count++;
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Ошибка при чтении файла: " + e.getMessage());
        }
        return count;
    }
    
    public static void countCharacters(String filePath) {
        int letters = 0;
        int digits = 0;
        int punctuation = 0;
        
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            int c;
            while ((c = reader.read()) != -1) {
                char character = (char) c;
                if (Character.isLetter(character)) {
                    letters++;
                } else if (Character.isDigit(character)) {
                    digits++;
                } else if (isPunctuation(character)) {
                    punctuation++;
                }
            }
            
            System.out.println("Буквы: " + letters);
            System.out.println("Цифры: " + digits);
            System.out.println("Знаки препинания: " + punctuation);
            
        } catch (IOException e) {
            System.out.println("Ошибка при чтении файла: " + e.getMessage());
        }
    }
    
    private static boolean isPunctuation(char c) {
        return ".,!?;:\"'-()[]{}".indexOf(c) != -1;
    }
    
    public static int replaceWordInFile(String filePath, String searchWord, String replaceWord) {
        int replacements = 0;
        StringBuilder content = new StringBuilder();
        
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                Pattern pattern = Pattern.compile("\\b" + Pattern.quote(searchWord) + "\\b");
                Matcher matcher = pattern.matcher(line);
                StringBuffer sb = new StringBuffer();
                
                while (matcher.find()) {
                    replacements++;
                    matcher.appendReplacement(sb, replaceWord);
                }
                matcher.appendTail(sb);
                content.append(sb.toString()).append("\n");
            }
        } catch (IOException e) {
            System.out.println("Ошибка при чтении файла: " + e.getMessage());
            return 0;
        }
        
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            writer.write(content.toString());
        } catch (IOException e) {
            System.out.println("Ошибка при записи файла: " + e.getMessage());
        }
        
        return replacements;
    }
    public static long mergeFiles(String[] filePaths) {
        long totalBytes = 0;
        String outputFile = filePaths[3];
        
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile))) {
            for (int i = 0; i < 3; i++) {
                File file = new File(filePaths[i]);
                if (!file.exists()) {
                    System.out.println("Файл не найден: " + filePaths[i]);
                    continue;
                }
                
                try (BufferedReader reader = new BufferedReader(new FileReader(filePaths[i]))) {
                    String line;
                    while ((line = reader.readLine()) != null) {
                        writer.write(line);
                        writer.newLine();
                        totalBytes += line.getBytes().length + 1;
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Ошибка при работе с файлами: " + e.getMessage());
        }
        
        return totalBytes;
    }
    
    public static Map<String, Integer> removeForbiddenWords(String filePath, List<String> forbiddenWords) {
        Map<String, Integer> removedCount = new HashMap<>();
        for (String word : forbiddenWords) {
            removedCount.put(word, 0);
        }
        
        StringBuilder content = new StringBuilder();
        
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                for (String word : forbiddenWords) {
                    Pattern pattern = Pattern.compile("\\b" + Pattern.quote(word) + "\\b", Pattern.CASE_INSENSITIVE);
                    Matcher matcher = pattern.matcher(line);
                    StringBuffer sb = new StringBuffer();
                    
                    while (matcher.find()) {
                        removedCount.put(word, removedCount.get(word) + 1);
                        matcher.appendReplacement(sb, "");
                    }
                    matcher.appendTail(sb);
                    line = sb.toString();
                }
                content.append(line).append("\n");
            }
        } catch (IOException e) {
            System.out.println("Ошибка при чтении файла: " + e.getMessage());
            return removedCount;
        }
        
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            writer.write(content.toString());
        } catch (IOException e) {
            System.out.println("Ошибка при записи файла: " + e.getMessage());
        }
        
        return removedCount;
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Выберите задание (1-7):");
        int choice = scanner.nextInt();
        scanner.nextLine();
        
        switch (choice) {
            case 1:
                System.out.println("Введите путь к файлу:");
                String filePath1 = scanner.nextLine();
                readFile(filePath1);
                break;
                
            case 2:
                System.out.println("Введите путь к файлу:");
                String filePath2 = scanner.nextLine();
                readFilePaginated(filePath2);
                break;
                
            case 3:
                System.out.println("Введите путь к файлу:");
                String filePath3 = scanner.nextLine();
                System.out.println("Введите слово для поиска:");
                String searchWord = scanner.nextLine();
                int count = countWordOccurrences(filePath3, searchWord);
                System.out.println("Слово '" + searchWord + "' встречается " + count + " раз(а)");
                break;
                
            case 4:
                System.out.println("Введите путь к файлу:");
                String filePath4 = scanner.nextLine();
                countCharacters(filePath4);
                break;
                
            case 5:
                System.out.println("Введите путь к файлу:");
                String filePath5 = scanner.nextLine();
                System.out.println("Введите слово для поиска:");
                String searchWord5 = scanner.nextLine();
                System.out.println("Введите слово для замены:");
                String replaceWord = scanner.nextLine();
                int replacements = replaceWordInFile(filePath5, searchWord5, replaceWord);
                System.out.println("Выполнено замен: " + replacements);
                break;
                
            case 6:
                String[] filePaths = new String[4];
                for (int i = 0; i < 4; i++) {
                    System.out.println("Введите путь к файлу " + (i + 1) + ":");
                    filePaths[i] = scanner.nextLine();
                }
                long bytesTransferred = mergeFiles(filePaths);
                System.out.println("Перенесено байт: " + bytesTransferred);
                break;
                
            case 7:
                System.out.println("Введите путь к файлу:");
                String filePath7 = scanner.nextLine();
                System.out.println("Введите запрещенные слова через запятую:");
                String forbiddenWordsInput = scanner.nextLine();
                List<String> forbiddenWords = Arrays.asList(forbiddenWordsInput.split(","));
                Map<String, Integer> removedWords = removeForbiddenWords(filePath7, forbiddenWords);
                System.out.println("Вырезанные слова:");
                for (Map.Entry<String, Integer> entry : removedWords.entrySet()) {
                    System.out.println(entry.getKey() + ": " + entry.getValue() + " раз(а)");
                }
                break;
                
            default:
                System.out.println("Неверный выбор");
        }
        
        scanner.close();
    }
}