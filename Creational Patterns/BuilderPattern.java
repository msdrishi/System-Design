/**
 * Builder Design Pattern
 * Construct complex objects step by step.
 */

class User {
    private String name;
    private String email;
    private int age;
    private String phone;

    private User(UserBuilder builder) {
        this.name = builder.name;
        this.email = builder.email;
        this.age = builder.age;
        this.phone = builder.phone;
    }

    static class UserBuilder {
        private String name;
        private String email;
        private int age;
        private String phone;

        public UserBuilder(String name) {
            this.name = name;
        }

        public UserBuilder email(String email) {
            this.email = email;
            return this;
        }

        public UserBuilder age(int age) {
            this.age = age;
            return this;
        }

        public UserBuilder phone(String phone) {
            this.phone = phone;
            return this;
        }

        public User build() {
            return new User(this);
        }
    }

    @Override
    public String toString() {
        return "User{name='" + name + "', email='" + email + "', age=" + age + ", phone='" + phone + "'}";
    }
}

public class BuilderPattern {
    public static void main(String[] args) {
        // Usage
        User user = new User.UserBuilder("John")
                .email("john@example.com")
                .age(30)
                .phone("123-456-7890")
                .build();

        System.out.println(user);
    }
}