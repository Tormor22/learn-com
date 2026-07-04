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

class Undergraduate extends Student {
    public int id;
    private String stepLevel;
    private boolean engPass;

    Undergraduate(int id, String f, String l) {
        super(f, l);
        this.id = id;
        this.stepLevel = "";
        this.engPass = false;
    }

    String computeLevel() {
        if (computeTotal() > 120 || computeTotal() < 1) {
            for (int i = 1; i <= 4; i++) {
                setTestScore(i, 0);
            }
            stepLevel = "NA";
            System.out.print("Invalid score ");
        } else if (computeTotal() >= 76 && computeTotal() <= 120) {
            engPass = true;
            System.out.print("Pass ");

            if (computeTotal() >= 76 && computeTotal() <= 100)
                stepLevel = "B2";
            else
                stepLevel = "C1";
        } else if (computeTotal() >= 1) {
            engPass = false;
            System.out.print("Not pass ");

            if (computeTotal() >= 1 && computeTotal() <= 25)
                stepLevel = "A1";
            else if (computeTotal() > 25 && computeTotal() <= 50)
                stepLevel = "A2";
            else
                stepLevel = "B1";
        }
        return stepLevel;
    }

    @Override
    void printInfo() {
        System.out.print(id + " ");
        super.printInfo();
        System.out.println(computeLevel());
    }
}

public class TestUndergraduate {
    public static void main(String args[]) {
        Scanner scan = new Scanner(System.in);
        int N = scan.nextInt();
        Undergraduate[] roster = new Undergraduate[N];
        for (int i = 0; i < N; i++) {
            int id = scan.nextInt();
            String fname = scan.next();
            String lname = scan.next();
            roster[i] = new Undergraduate(id, fname, lname);
            // Your code: create Undergraduate object
            for (int j = 1; j <= 4; j++) {
                int score = scan.nextInt();
                // Your code: call setTestScore
                roster[i].setTestScore(j, score);
            }
        }
        boolean found = false;
        int rosterId = scan.nextInt();
        for (int i = 0; i < N; i++) {
            if (roster[i].id == rosterId) {
                found = true;
                // Your code: call printInfo
                roster[i].printInfo();
                for (int j = 1; j <= 4; j++) {
                    System.out.print(roster[i].getTestScore(j) + " ");
                }
                System.out.println();
            }
        }
        // Your code to print “Not found”
        if (!found) {
            System.out.println("Not found");
        }
    }
}