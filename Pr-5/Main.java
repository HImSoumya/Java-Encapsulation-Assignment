class Result {
    private int marks;

    public void setMarks(int marks) {
        if (marks >= 0 && marks <= 100) {
            this.marks = marks;
        } else {
            System.out.println("Invalid marks! Enter between 0 and 100.");
        }
    }

    public int getMarks() {
        return marks;
    }

    public String getResultStatus() {
        if (marks >= 40) {
            return "Pass";
        } else {
            return "Fail";
        }
    }

    public double getPercentage() {
        return marks; // since total is 100
    }
}

public class Main {
    public static void main(String[] args) {
        Result r = new Result();

        r.setMarks(75);

        System.out.println("Marks: " + r.getMarks());
        System.out.println("Result: " + r.getResultStatus());
        System.out.println("Percentage: " + r.getPercentage() + "%");
    }
}