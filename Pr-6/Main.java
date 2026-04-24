class FileAccess {
    private String content;

    public FileAccess(String content) {
        this.content = content;
    }

    public String readFile(String role) {
        if (role.equals("admin")) {
            return content;
        } else {
            return "Access Denied";
        }
    }
}

public class Main {
    public static void main(String[] args) {
        FileAccess file = new FileAccess("Confidential Data");

        System.out.println(file.readFile("user"));
        System.out.println(file.readFile("admin"));
    }
}