class UserProfile {
    private String username;
    private String email;

    public UserProfile(String username, String email) {
        this.username = username;

        if (email.contains("@")) {
            this.email = email;
        } else {
            this.email = "default@email.com";
        }
    }

    public String getEmail() {
        return email;
    }
}

class Main {
    public static void main(String[] args) {
        UserProfile u = new UserProfile("user1", "invalidemail");

        System.out.println("Email: " + u.getEmail());
    }
}