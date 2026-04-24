import java.util.Scanner;

class LoginSystem {
    private String username;
    private String password;
    private int attempts = 3;

    public void setUsername(String name) {
        if (name != null && !name.isEmpty()) {
            username = name;
        } else {
            System.out.println("Username can't be blank...");
        }
    }

    public void setPassword(String pass) {
        if (pass != null && !pass.isEmpty()) {
            password = pass;
        } else {
            System.out.println("Password can't be blank...");
        }
    }

    public boolean login(String uname, String pass) {
        if (username.equals(uname) && password.equals(pass)) {
            System.out.println("Hello, " + username + " welcome back...");
            return true;
        } else {
            attempts--;
            System.out.println("Invalid username or password...");
            System.out.println(attempts + " attempts left...");
            return false;
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LoginSystem user = new LoginSystem();

        System.out.print("Enter username: ");
        String username = sc.nextLine();
        user.setUsername(username);

        System.out.print("Enter password: ");
        String password = sc.nextLine();
        user.setPassword(password);

        System.out.println("Enter your credentials for login");

        for (int i = 0; i < 3; i++) {
            System.out.print("Enter username: ");
            String uname = sc.nextLine();

            System.out.print("Enter password: ");
            String pass = sc.nextLine();

            if (user.login(uname, pass)) {
                break;
            }
        }

        sc.close();
    }
}