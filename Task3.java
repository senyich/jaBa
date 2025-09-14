import java.util.*;

class Client {
    String name;
    int priority;
    Date time;
    
    public Client(String name, int priority) {
        this.name = name;
        this.priority = priority;
        this.time = new Date();
    }
    
    public String toString() {
        return name + " (приоритет: " + priority + ", время: " + time + ")";
    }
}

public class Task3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PriorityQueue<Client> requestQueue = new PriorityQueue<>(
            (a, b) -> Integer.compare(b.priority, a.priority)
        );
        Queue<Client> statistics = new LinkedList<>();
        
        while (true) {
            System.out.println("\nМеню:");
            System.out.println("1. Добавить клиента в очередь");
            System.out.println("2. Обработать следующего клиента");
            System.out.println("3. Показать статистику запросов");
            System.out.println("0. Выход");
            
            int choice = scanner.nextInt();
            scanner.nextLine();
            
            switch (choice) {
                case 1:
                    System.out.println("Введите имя клиента:");
                    String name = scanner.nextLine();
                    System.out.println("Введите приоритет (чем больше число, тем выше приоритет):");
                    int priority = scanner.nextInt();
                    Client client = new Client(name, priority);
                    requestQueue.add(client);
                    statistics.add(client);
                    System.out.println("Клиент добавлен в очередь");
                    break;
                    
                case 2:
                    if (!requestQueue.isEmpty()) {
                        Client nextClient = requestQueue.poll();
                        System.out.println("Обрабатывается: " + nextClient);
                    } else {
                        System.out.println("Очередь пуста");
                    }
                    break;
                    
                case 3:
                    System.out.println("Статистика запросов:");
                    for (Client stat : statistics) {
                        System.out.println(stat);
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