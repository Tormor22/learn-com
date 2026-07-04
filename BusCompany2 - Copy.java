

import java.util.Scanner;
class Bus {
 String namebus;
    int type;
    int seat;
    int count = 0;
    int rep = 0;
    int suc = 0;

    Bus(String ids, int type, int count) {
        this.namebus = ids;
        this.type = type;
        this.seat = count;
    }

    public void printStats() {
        System.out.println(namebus);
        if(type == 1)System.out.println("Fan");
        if(type == 2)System.out.println("P1");
        if(type == 3)System.out.println("VIP");
        
        System.out.println(count+" "+seat);
        if(count<=seat && rep == 0 && suc == 0){
            System.out.println("Active");
        }
        else{
            System.out.println("Inactive");
        }
    }

    boolean reserve(int k){
        if(count<=seat && k>=0 && rep == 0){
            count +=k;
            return true;
        }
        else{
            return false;
        }
        
    }
    void sendToRepair(){
        rep = 1;
    }
    void backToService(){
        rep = 0;
    }
}
public class BusCompany2 {
 public static void main(String[] args) {
 Scanner scan = new Scanner(System.in);
 String id = scan.next();
 int type = scan.nextInt();
 int seats = scan.nextInt();
 Bus b = new Bus(id, type, seats);

 int N = scan.nextInt();
 for(int i = 0; i < N; ++i) {
 int P = scan.nextInt();
 int K = scan.nextInt();
 if(P == 1)
 b.reserve(K);
 else if(P == 2)
 b.sendToRepair();
 else if(P == 3)
 b.backToService();
 b.printStats();
 }
 }
}
