import java.util.*;

public class Task1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Integer> numbers = new ArrayList<>();
        
        System.out.println("Введите числа через пробел:");
        String input = scanner.nextLine();
        String[] inputNumbers = input.split(" ");
        
        for (String num : inputNumbers) {
            numbers.add(Integer.parseInt(num));
        }
        
        while (true) {
            System.out.println("\nМеню:");
            System.out.println("1. Добавить элемент в список");
            System.out.println("2. Удалить элемент из списка");
            System.out.println("3. Показать содержимое списка");
            System.out.println("4. Проверить есть ли значение в списке");
            System.out.println("5. Заменить значение в списке");
            System.out.println("0. Выход");
            
            int choice = scanner.nextInt();
            
            switch (choice) {
                case 1:
                    System.out.println("Введите число для добавления:");
                    int addNum = scanner.nextInt();
                    numbers.add(addNum);
                    System.out.println("Число добавлено");
                    break;
                    
                case 2:
                    System.out.println("Введите число для удаления:");
                    int removeNum = scanner.nextInt();
                    if (numbers.remove(Integer.valueOf(removeNum))) {
                        System.out.println("Число удалено");
                    } else {
                        System.out.println("Число не найдено");
                    }
                    break;
                    
                case 3:
                    System.out.println("Содержимое списка: " + numbers);
                    break;
                    
                case 4:
                    System.out.println("Введите число для проверки:");
                    int checkNum = scanner.nextInt();
                    if (numbers.contains(checkNum)) {
                        System.out.println("Число найдено в списке");
                    } else {
                        System.out.println("Число не найдено");
                    }
                    break;
                    
                case 5:
                    System.out.println("Введите число для замены:");
                    int oldNum = scanner.nextInt();
                    System.out.println("Введите новое число:");
                    int newNum = scanner.nextInt();
                    int index = numbers.indexOf(oldNum);
                    if (index != -1) {
                        numbers.set(index, newNum);
                        System.out.println("Число заменено");
                    } else {
                        System.out.println("Число не найдено");
                    }
                    break;
                    
                case 0:
                    System.out.println("Выход из программы");
                    return;
                    
                default:
                    System.out.println("Неверный выбор");
            }
        }
    }
}