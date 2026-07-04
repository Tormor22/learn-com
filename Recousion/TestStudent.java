import java.util.Scanner;

class Student {
    final static int NUM_TEST = 4;

    public String firstName;
    public String lastName;
    private int[] stepScore;

    Student(String f, String l) {
        this.firstName = f;
        this.lastName = l;
        stepScore = new int[NUM_TEST];
    }

    int getTestScore(int idx) {
        return stepScore[idx - 1];
    }

    void setTestScore(int idx, int score) {
        stepScore[idx - 1] = score;
    }

    int computeTotal() {
        int sum = 0;
        for (int i = 0; i < NUM_TEST; i++) {
            sum += stepScore[i];
        }
        return sum;
    }

    void printInfo() {
        System.out.println(firstName + " " + lastName + " " + computeTotal());
    }

}

public class TestStudent {
    public static void main(String args[]) {
        Scanner scan = new Scanner(System.in);
        int N = scan.nextInt();
        Student[] roster = new Student[N];
        for (int i = 0; i < N; i++) {
            String fname = scan.next();
            String lname = scan.next();
            roster[i] = new Student(fname, lname);
            for (int j = 1; j <= 4; j++) {
                int score = scan.nextInt();
                roster[i].setTestScore(j, score);// Your code: call setTestScore
            }
            roster[i].printInfo();// Your code: call printInfo
        }
        int K = scan.nextInt();
        for (int i = 0; i < K; i++) {
            int rosterNum = scan.nextInt();
            int testNum = scan.nextInt();
            System.out.println(roster[rosterNum - 1].getTestScore(testNum));
        }
    }
}