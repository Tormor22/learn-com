import java.util.Scanner;
class Account {
// Enter Your Code Here.
    String name;
    String code;
    double balance;
    boolean active = false;
    Saving save;

    Account(String name,String code,double balance){
        this.name = name;
        this.code = code;
        this.balance = balance;
        System.out.println("Open account");
        active = true;
    }
    
    void printInfo(){
        System.out.print(name+", "+code+", "+balance+", ");
        if(active)System.out.println("active");
        else System.out.println("inactive");
    }
    void checkBalance(){
        System.out.println(balance);
    }
    void deposit(double dep){
        if(active){
            balance += dep;
            System.out.println(balance+" "+active);
        }
    }   
    void withdrawn(double with){
        if(active && balance >= with){
            balance -= with;
            System.out.println(balance+" "+active);
        }else{
            System.out.println("false");
        }
    }
}

class Saving {
    Account account;
    String phone = "";
    String id = "";
    boolean promptPay = false;

    Saving(Account account){
        this.account = account;
        boolean promptPay = false;
        System.out.println("Saving account");
    }
    
    void printInfo(){
        account.printInfo();
        if(promptPay == true){
            System.out.print("PromptPay");
        if(id.length() == 13) System.out.print(", " + id);
        if(phone.length() == 10) System.out.print(", " + phone);
        System.out.println();
        }else System.out.println("no PromptPay");
    }
    void closeAccount(){
        account.active = false;
        printInfo();
    }

    void openPromptPay(int fix,String id){
        if(fix == 1){
            if(id.length()==13){
                this.id = id;
                promptPay = true;
                System.out.println(promptPay);
            }else System.out.println("false");
        }
        if(fix == 2){
            if(id.length() == 10){
                this.phone = id;
                promptPay = true;
                System.out.println(promptPay);
            }else System.out.println("false");
        }
    }

}
public class BankAccount2 {
public static void main(String[] args) {
 Scanner scan = new Scanner(System.in);
 String name = scan.nextLine();
 String code = scan.nextLine();
 double money = scan.nextDouble();
 /* Your Code: create Account object*/
 Account ac = new Account(name, code, money);
 Saving save = new Saving(ac);
 int N = scan.nextInt();
 for(int i = 0; i < N; ++i) {
 /* Your Code */
    int rule = scan.nextInt();
    if(rule == 1) save.printInfo();
    else if(rule == 2) ac.checkBalance();
    else if(rule == 3) save.closeAccount();
    else if(rule == 4) {
        double dep = scan.nextDouble();
        ac.deposit(dep);
    }
    else if(rule == 5){
        double with = scan.nextDouble();
        ac.withdrawn(with);
    }
    else if(rule == 6){
        int fix = scan.nextInt();
        String id = scan.next();
        save.openPromptPay(fix,id);
    }
 }
}
}