class Vote {
    private int age;
    private boolean hasVoted;

    public void setAge(int age) {
        this.age = age;
    }

    public void vote() {
        if (age < 18) {
            System.out.println("Not eligible to vote");
        } else if (hasVoted) {
            System.out.println("Already voted");
        } else {
            hasVoted = true;
            System.out.println("Vote successful");
        }
    }
}

class Main {
    public static void main(String[] args) {
        Vote v = new Vote();
        v.setAge(20);

        v.vote();
        v.vote();
    }
}