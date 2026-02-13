// ===================== Bad Example =======================
class User {
    String name;
    int age;
    String email;
    String phone;

    public User(String name, int age, String email, String phone) {
        this.name = name;
        this.age = age;
        this.email = email;
        this.phone = phone;
    }
}
// Hard to read
// Parameter confusion
// Not flexible

// ===================== Good Example =======================
class User{
    private final String name;
    private final int age;
    private final String email;
    private final String phone;

    private User(Builder builder){
        this.name = builder.name;
        this.age = builder.age;
        this.email = builder.email;
        this.phone = builder.phone;
    }

    public static class Builder{
        private String name;
        private int age;
        private String email;
        private String phone;

        public Builder name(String name){
            this.name = name;
            return this;
        }

        public Builder age(int age){
            this.age = age;
            return this;
        }

        public Builder email(String email){
            this.email =  email;
            return this;
        }

        public Builder phone(String phone){
            this.email =  email;
            return this;
        }

        public User build(){
            return new User(this)
        }
    }
}

// Readable
// Flexible
// Immutable


// usage
User user = new User.Builder()
                    .name("xyz")
                    .age(25)
                    .email("xyz@gmail.com")
                    .phone("99999999999")
                    .build()