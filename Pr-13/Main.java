class Product {
    private String name;
    private double price;

    public Product(String name, double price) {
        this.name = name;
        if (price >= 0) {
            this.price = price;
        } else {
            this.price = 100;
        }
    }

    public void applyDiscount(double percent) {
        if (percent > 0 && percent <= 100) {
            price = price - (price * percent / 100);
        }
    }

    public double getPrice() {
        return price;
    }
}

class Main {
    public static void main(String[] args) {
        Product p = new Product("Phone", 20000);

        p.applyDiscount(10);
        System.out.println("Price: " + p.getPrice());
    }
}