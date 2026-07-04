package bbn;

import java.util.Scanner;

import Bus;

class Bus {

    String namebus;
    int type;
    int seat;
    int count = 0;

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
        if(count==0){
            System.out.println("Active");
        }
    }
}

public class BusCompany1 {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String id = scan.next();
        int type = scan.nextInt();
        int seats = scan.nextInt();
        Bus b = new Bus(id, type, seats);
        b.printStats();
    }
}
