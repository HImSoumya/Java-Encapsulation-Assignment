class Student {
    private String name;
    private int marks;

    public Student(String name, int marks) {
        this.name = name;
        if (marks >= 0 && marks <= 100) {
            this.marks = marks;
        } else {
            this.marks = 0;
        }
    }

    public String getName() {
        return name;
    }

    public int getMarks() {
        return marks;
    }
}

class Main {
    public static void main(String[] args) {
        Student s = new Student("Soumya RB", 85);

        System.out.println(s.getName());
        System.out.println(s.getMarks());
    }
}