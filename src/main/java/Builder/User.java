package Builder;

public class User {

    private final String name;
    private final String password;
    private final String email;
    private final String lastName;

    public User(Builder builder) {

        this.name = builder.name;
        this.password = builder.password;
        this.email = builder.email;
        this.lastName = builder.lastName;
    }

    public String getName() {
        return name;
    }

    public String getPassword() {
        return password;
    }

    public String getEmail() {
        return email;
    }

    public String getLastName() {
        return lastName;
    }

    @Override
    public String toString() {

        return "Пользователь " + "имя: " + name +
                ", пароль: " + password +
                ", email: " + email +
                ", фамилия: " + lastName;
    }

    public static class Builder {

        // обязательные поля
        private String name;
        private String password;
        private String email;

        // необязательные поля
        private String lastName = "Не указана";

        public Builder(String name, String password, String email) {
            this.name = name;
            this.password = password;
            this.email = email;
        }

        public Builder lastName(String lastName) {
            if (lastName == null || lastName.trim().isEmpty()) {
                this.lastName = "Не указана";
            } else {
                this.lastName = lastName.trim();
            }
            return this;
        }

        public User build() {
            validate();
            return new User(this);
        }

        private void validate() {
            if (name == null || name.trim().isEmpty()) {
                throw new IllegalArgumentException("Имя не может быть пустым.");
            }

            if (email == null || email.trim().isEmpty()) {
                throw new IllegalArgumentException("email не может быть пустым.");
            }

            if (password == null || password.isEmpty()) {
                throw new IllegalArgumentException("Пароль не может быть пустым.");
            }
        }
    }
}