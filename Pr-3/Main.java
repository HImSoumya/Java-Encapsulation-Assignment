class Employee {
    private double salary;
    private double bonus;

    public void setSalary(double salary) {
        if (salary > 0) {
            this.salary = salary;
        } else {
            System.out.println("Invalid salary");
        }
    }

    public double getSalary() {
        return salary;
    }

    public void calculateBonus(int performanceRating) {
        if (performanceRating >= 4) {
            bonus = salary * 0.10;
        } else {
            bonus = 0;
        }
    }

    public double getTotalSalary() {
        return salary + bonus;
    }
}

public class Main {
    public static void main(String[] args) {
        Employee emp = new Employee();

        emp.setSalary(50000);
        emp.calculateBonus(5);

        System.out.println("Salary: " + emp.getSalary());
        System.out.println("Total Salary (with bonus): " + emp.getTotalSalary());
    }
}