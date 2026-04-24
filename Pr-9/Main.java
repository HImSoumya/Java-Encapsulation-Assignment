class ProductInventory {
    private int stock;

    public void addStock(int quantity) {
        if (quantity > 0) {
            stock += quantity;
        }
    }

    public void removeStock(int quantity) {
        if (quantity > 0 && quantity <= stock) {
            stock -= quantity;
        } else {
            System.out.println("Invalid operation");
        }
    }

    public int getStock() {
        return stock;
    }
}

class Main {
    public static void main(String[] args) {
        ProductInventory p = new ProductInventory();

        p.addStock(10);
        p.removeStock(5);
        p.removeStock(10);

        System.out.println("Stock: " + p.getStock());
    }
}