import java.util.PriorityQueue;
import java.util.Queue;

public class QueueManager {
    private Queue<String> queue;

    public QueueManager() {
        queue = new PriorityQueue<>();
    }

    // Добавление людей в очередь (для тестов)
    public void addPerson(String name) {
        queue.offer(name);
    }

    // Добавляем предустановленный список
    public void addDefaultPersons() {
        queue.offer("Anya");
        queue.offer("Sveta");
        queue.offer("Olya");
        queue.offer("Alexandra");
        queue.offer("Ruslana");
        queue.offer("Olesya");
        queue.offer("Vika");
    }

    // Основной метод: решает, кто пойдёт в кино (друг записался или нет)
    public String getNextPerson(boolean friendSignedUp) {
        if (queue.isEmpty()) {
            return null;
        }
        // Если друг записался — берём следующего из очереди (poll)
        // Если нет — тоже берём следующего (в оригинале оба случая делают poll)
        // В исходном коде оба блока одинаковы, поэтому условие избыточно.
        // Оставим логику: при любом раскладе возвращаем первого в очереди.
        return queue.poll();
    }

    // Проверка, пуста ли очередь
    public boolean isEmpty() {
        return queue.isEmpty();
    }

    // Получить размер очереди (для тестов)
    public int size() {
        return queue.size();
    }
}