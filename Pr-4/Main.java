class Cart {
    private int totalItems;
    private double totalPrice;

    public Cart() {
        totalItems = 0;
        totalPrice = 0;
    }

    public void addItem(int quantity, double price) {
        if (quantity > 0 && price >= 0) {
            totalItems += quantity;
            totalPrice += quantity * price;
            System.out.println("Item added successfully");
        } else {
            System.out.println("Invalid quantity or price");
        }
    }

    public double calculateTotalBill() {
        return totalPrice;
    }

    public int getTotalItems() {
        return totalItems;
    }
}

public class Main {
    public static void main(String[] args) {
        Cart cart = new Cart();

        cart.addItem(2, 100);
        cart.addItem(1, 50);
        cart.addItem(-1, 30);  

        System.out.println("Total Items: " + cart.getTotalItems());
        System.out.println("Total Bill: " + cart.calculateTotalBill());
    }
}