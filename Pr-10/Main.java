class PasswordManager {
    private String password;

    public void setPassword(String password) {
        if (password.matches(".*[A-Z].*") && password.matches(".*\\d.*")) {
            this.password = password;
            System.out.println("Password set successfully");
        } else {
            System.out.println("Weak password");
        }
    }
}

class Main {
    public static void main(String[] args) {
        PasswordManager pm = new PasswordManager();

        pm.setPassword("abc");       // weak
        pm.setPassword("Abc123");    // strong
    }
}