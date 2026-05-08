
import java.util.PriorityQueue;
import java.util.Queue;

public class Main {
    public static void main(String[] args) {
        QueueManager manager = new QueueManager();
        manager.addDefaultPersons();

        boolean friendSignedUp = Math.random() < 0.5;
        String next = manager.getNextPerson(friendSignedUp);

        if (next != null) {
            System.out.println(next);
        } else {
            System.out.println("Очередь пуста");
        }
    }
}