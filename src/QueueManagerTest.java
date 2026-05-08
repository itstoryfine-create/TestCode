import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

public class QueueManagerTest {

    private QueueManager manager;

    // Подготовка перед каждым тестом
    @BeforeEach
    public void setUp() {
        manager = new QueueManager();
        manager.addDefaultPersons(); // добавляем 7 имён
    }

    // Тест 1: проверка, что getNextPerson возвращает первый элемент (и удаляет его)
    @Test
    public void testGetNextPerson_returnsFirstElement() {
        String first = manager.getNextPerson(true); // true – друг записался
        assertEquals("Alexandra", first); // так как PriorityQueue сортирует по алфавиту
        assertEquals(6, manager.size());   // размер уменьшился на 1
    }

    // Тест 2: проверка поведения при пустой очереди
    @Test
    public void testGetNextPerson_onEmptyQueue_returnsNull() {
        // Извлекаем всех 7 человек
        for (int i = 0; i < 7; i++) {
            manager.getNextPerson(true);
        }
        assertTrue(manager.isEmpty());
        assertNull(manager.getNextPerson(false));
    }

    // Тест 3: проверка, что аргумент friendSignedUp не влияет на результат
    // (в нашей реализации оба варианта делают одно и то же)
    @Test
    public void testGetNextPerson_friendSignedUpDoesNotMatter() {
        String withFriend = manager.getNextPerson(true);
        // Создаём новый менеджер, чтобы очередь была снова полной
        QueueManager manager2 = new QueueManager();
        manager2.addDefaultPersons();
        String withoutFriend = manager2.getNextPerson(false);

        assertEquals(withFriend, withoutFriend);
    }
}