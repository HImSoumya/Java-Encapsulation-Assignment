class Ride {
    private double distance;
    private double fare;

    public void setDistance(double distance) {
        if (distance > 0) {
            this.distance = distance;
            this.fare = distance * 10;
        }
    }

    public double getFare() {
        return fare;
    }
}

class Main {
    public static void main(String[] args) {
        Ride r = new Ride();
        r.setDistance(15);

        System.out.println("Fare: " + r.getFare());
    }
}