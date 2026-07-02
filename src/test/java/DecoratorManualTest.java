import Decorator.*;

public class DecoratorManualTest {
    public static void main(String[] args) {
        Car sedan = new Sedan();
        System.out.println(sedan.getDescription() + " $" + sedan.cost());

        Car suv = new Suv();
        suv = new CarWheels(suv);
        suv = new CarAlarm(suv);

        System.out.println(suv.getDescription() + " $" + suv.cost());

        // Проверка null
        try {
            new CarWheels(null);
        } catch (IllegalArgumentException e) {
            System.out.println("Поймано ожидаемое исключение: " + e.getMessage());
        }
    }
}
