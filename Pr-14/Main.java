class Vehicle {
    private int speed;

    public Vehicle(int speed) {
        if (speed > 150) {
            this.speed = 150;
        } else {
            this.speed = speed;
        }
    }

    public int getSpeed() {
        return speed;
    }
}

class Main {
    public static void main(String[] args) {
        Vehicle v = new Vehicle(180);

        System.out.println("Speed: " + v.getSpeed());
    }
}