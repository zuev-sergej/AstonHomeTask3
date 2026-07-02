import Builder.User;

public class BuilderManualTest {
    public static void main(String[] args) {

        User user1 = new User.Builder("Иван", "123weer55", "ivan@mail.ru")
                .build();

        System.out.println(user1);


        try {
            User userWithoutName = new User.Builder("", "12345rr", "ivan@mail.ru")
                    .lastName("Иванов")
                    .build();
            System.out.println(userWithoutName);
        } catch (IllegalArgumentException e) {
            System.out.println("Поймано ожидаемое исключение: " + e.getMessage());
        }

        try {
            User userWithoutEmail = new User.Builder("Иван", "12345rr", "")
                    .lastName("Иванов")
                    .build();
            System.out.println(userWithoutEmail);
        } catch (IllegalArgumentException e) {
            System.out.println("Поймано ожидаемое исключение: " + e.getMessage());
        }

        try {
            User userWithoutPassword = new User.Builder("Иван", "", "ivan@mail.ru")
                    .lastName("Иванов")
                    .build();
            System.out.println(userWithoutPassword);
        } catch (IllegalArgumentException e) {
            System.out.println("Поймано ожидаемое исключение: " + e.getMessage());
        }

    }
}
