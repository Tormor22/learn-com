
import java.util.Scanner;

class Dept {

    int income;
    int expense;
    int ministryBudget;
    int eduFee;
    int serviceFee;
    int donation;
    int salary;
    int electricity;
    int cost;

    public void computeIncome(int num, int Student) {
        this.ministryBudget = (num * 500000) + (Student * 3000);
        this.eduFee = Student * 5000;
        this.serviceFee = 300000;
        this.donation = 100000;
        this.income = ministryBudget + eduFee + serviceFee + donation;
    }

    public void computeExpense(int num, int Student) {
        this.salary = num * 600000;
        this.electricity = (num + Student) * 2000;
        this.cost = Student * 4000;

        this.expense = salary + electricity + cost;
    }

    public void printreport() {
        System.out.println("total income = " + income);
        System.out.println("total expense = " + expense);
        System.out.println("income - expense = " + (income - expense));
    }

    public void printreportin() {
        System.out.println("ministry budget = " + ministryBudget);
        System.out.println("education fee = " + eduFee);
        System.out.println("service fee = " + serviceFee);
        System.out.println("donation = " + donation);
    }

    public void printreportout() {
        System.out.println("salary = " + salary);
        System.out.println("electricity = " + electricity);
        System.out.println("educational cost = " + cost);
    }

    public Dept(int num, int Student) {
        computeIncome(num, Student);
        computeExpense(num, Student);
        printreport();
        printreportin();
        printreportout();
    }
}

public class Department1 {

    public static void main(String[] var0) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int Student = sc.nextInt();
        Dept t = new Dept(num, Student);
    }

}
