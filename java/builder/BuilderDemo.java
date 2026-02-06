public class BuilderDemo {

    public static void main(String[] args) {

        // BAD WAY
        BadUser u1 = new BadUser(
                "Kriti",
                "kriti@gmail.com",
                22,
                null,
                "Delhi",
                true
        );

        BadUser u2 = new BadUser(
                "Aman",
                "aman@gmail.com",
                0,
                "9999999999",
                null,
                false
        );

        System.out.println("Bad users created");

        // GOOD WAY (Builder)

        User good1 = new User.Builder("Kriti", "kriti@gmail.com")
                .age(22)
                .address("Delhi")
                .subscribed(true)
                .build();

        User good2 = new User.Builder("Aman", "aman@gmail.com")
                .phone("9999999999")
                .build();

        good1.show();
        good2.show();
    }
}

/* ========== BAD VERSION ========== */

class BadUser {
    String name;
    String email;
    int age;
    String phone;
    String address;
    boolean subscribed;

    public BadUser(String name, String email, int age, String phone,
                   String address, boolean subscribed) {
        this.name = name;
        this.email = email;
        this.age = age;
        this.phone = phone;
        this.address = address;
        this.subscribed = subscribed;
    }
}

/* ========== BUILDER VERSION ========== */

class User {

    private String name;
    private String email;
    private int age;
    private String phone;
    private String address;
    private boolean subscribed;

    private User(Builder builder) {
        this.name = builder.name;
        this.email = builder.email;
        this.age = builder.age;
        this.phone = builder.phone;
        this.address = builder.address;
        this.subscribed = builder.subscribed;
    }

    public static class Builder {

        private String name;
        private String email;
        private int age;
        private String phone;
        private String address;
        private boolean subscribed;

        public Builder(String name, String email) {
            this.name = name;
            this.email = email;
        }

        public Builder age(int age) {
            this.age = age;
            return this;
        }

        public Builder phone(String phone) {
            this.phone = phone;
            return this;
        }

        public Builder address(String address) {
            this.address = address;
            return this;
        }

        public Builder subscribed(boolean subscribed) {
            this.subscribed = subscribed;
            return this;
        }

        public User build() {
            return new User(this);
        }
    }

    public void show() {
        System.out.println(
                name + " | " + email + " | " + age + " | " +
                phone + " | " + address + " | " + subscribed
        );
    }
}
