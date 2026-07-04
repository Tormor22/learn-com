
import java.util.Scanner;

class CPU {
    public String model;
    public int clocks;
    public int socket;
    public int memtype;
    public boolean valid = false;
    
    CPU(String model,int clock,int socket,int mem){
        this.model = model;
        this.clocks = clock;
        this.socket = socket;
        this.memtype = mem;
    }


    boolean isValidSpec(){
    if(model != null && model.length() > 0 
        && clocks > 0 
        && socket > 0 
        && memtype > 0 && memtype <= 10){
        return true;
    }
    return false;
}

    void printInfo(){
        System.out.println(model);
        System.out.println(clocks);
        System.out.println(socket);
        System.out.println(memtype);
        
            System.out.println(isValidSpec());
    }

}

public class CPUSpec {
// Do not change the main method.

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String model = scan.nextLine();
        int clocks = scan.nextInt();
        int socket = scan.nextInt();
        int memType = scan.nextInt();
        if (model.length() == 0 && socket % 2 == 0)
            model = null;
        CPU cpu = new CPU(model, clocks, socket, memType);
        cpu.printInfo();
    }
}
