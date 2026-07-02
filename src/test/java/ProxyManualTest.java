import Proxy.Document;
import Proxy.DocumentProxy;

public class ProxyManualTest {
    public static void main(String[] args) {
        Document admin = new DocumentProxy("admin");
        admin.view();

        Document user = new DocumentProxy("user");
        user.view();

        // Проверка null
        try {
            Document admin1 = new DocumentProxy(null);
        } catch (IllegalArgumentException e) {
            System.out.println("Поймано ожидаемое исключение: " + e.getMessage());
        }
    }
}
