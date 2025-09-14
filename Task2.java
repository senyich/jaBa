import java.util.*;

public class Task2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Map<String, String> users = new HashMap<>();
        
        while (true) {
            System.out.println("\nМеню:");
            System.out.println("1. Добавить нового пользователя");
            System.out.println("2. Удалить существующего пользователя");
            System.out.println("3. Проверить существует ли пользователь");
            System.out.println("4. Изменить логин существующего пользователя");
            System.out.println("5. Изменить пароль существующего пользователя");
            System.out.println("0. Выход");
            
            int choice = scanner.nextInt();
            scanner.nextLine();
            
            switch (choice) {
                case 1:
                    System.out.println("Введите логин:");
                    String login = scanner.nextLine();
                    System.out.println("Введите пароль:");
                    String password = scanner.nextLine();
                    users.put(login, password);
                    System.out.println("Пользователь добавлен");
                    break;
                    
                case 2:
                    System.out.println("Введите логин для удаления:");
                    String removeLogin = scanner.nextLine();
                    if (users.remove(removeLogin) != null) {
                        System.out.println("Пользователь удален");
                    } else {
                        System.out.println("Пользователь не найден");
                    }
                    break;
                    
                case 3:
                    System.out.println("Введите логин для проверки:");
                    String checkLogin = scanner.nextLine();
                    if (users.containsKey(checkLogin)) {
                        System.out.println("Пользователь существует");
                    } else {
                        System.out.println("Пользователь не существует");
                    }
                    break;
                    
                case 4:
                    System.out.println("Введите старый логин:");
                    String oldLogin = scanner.nextLine();
                    if (users.containsKey(oldLogin)) {
                        System.out.println("Введите новый логин:");
                        String newLogin = scanner.nextLine();
                        String userPassword = users.get(oldLogin);
                        users.remove(oldLogin);
                        users.put(newLogin, userPassword);
                        System.out.println("Логин изменен");
                    } else {
                        System.out.println("Пользователь не найден");
                    }
                    break;
                    
                case 5:
                    System.out.println("Введите логин:");
                    String changePassLogin = scanner.nextLine();
                    if (users.containsKey(changePassLogin)) {
                        System.out.println("Введите новый пароль:");
                        String newPassword = scanner.nextLine();
                        users.put(changePassLogin, newPassword);
                        System.out.println("Пароль изменен");
                    } else {
                        System.out.println("Пользователь не найден");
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