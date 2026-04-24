class Account {
    private final double balance;

    public Account(double balance) {
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }
}

class Main {
    public static void main(String[] args) {
        Account acc = new Account(5000);

        System.out.println("Balance: " + acc.getBalance());
    }
}