import java.util.Scanner;

class CPU {
    public String model;
    public int clocks;
    public int socket;
    public int memType;
    public boolean valid = true;

    CPU(String model, int clocks, int socket, int memType) {
        this.model = model;
        this.clocks = clocks;
        this.socket = socket;
        this.memType = memType;
        isValidSpec();
    }

    boolean isValidSpec() {
        if (model != null 
            && model.length() > 0 
            && clocks > 0 
            && socket > 0 
            && memType > 0 
            && memType <=10
            ) {
            valid = true;
        } else {
            valid = false;
        }
        return valid;
    }

    void printInfo() {
        System.out.println(model);
        System.out.println(clocks);
        System.out.println(socket);
        System.out.println(memType);
        System.out.println(valid);
    }
}

class MainBoard {
    public String model;
    public int socket;
    public int memType;
    public boolean valid = true;

    MainBoard(String model, int socket, int memType) {
        this.model = model;
        this.socket = socket;
        this.memType = memType;
        isValidSpec();
    }

    boolean isValidSpec() {
        if (model != null 
            && model.length() > 0 
            && socket > 0 
            && memType > 0
            && memType <=10
            ) {
            valid = true;
            return valid;
        } else {
            valid = false;
            return valid;
        }
    }

    void printInfo() {
        System.out.println(model);
        System.out.println(socket);
        System.out.println(memType);
        System.out.println(valid);
    }
}

class Computer {
    CPU cpu;
    MainBoard mb;
    boolean valid = true;

    Computer(CPU cpu, MainBoard mb) {
        this.cpu = cpu;
        this.mb = mb;
        isValidCom();
    }

    boolean isValidCom() {
        if (!cpu.valid || !mb.valid) {
            valid = false;
            return  false;
        }
        if(cpu.socket == mb.socket && cpu.memType == mb.memType) {
            valid = true;

        } else {
            valid = false;
        }
        return valid;
    }

    void printInfo() {
        if (!valid) {
            
            System.out.println("Invalid Spec");
            cpu.printInfo();
            mb.printInfo();
        } else {
            
            System.out.println(cpu.model);
            System.out.println(cpu.clocks);
            System.out.println(mb.model);
            System.out.println(mb.socket);
            System.out.println(mb.memType);
        }
    }
}

public class MBCompat {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String model = scan.nextLine();
        int clocks = scan.nextInt();
        int socket = scan.nextInt();
        int memType = scan.nextInt();

        if (model.length() == 0 && socket % 2 == 0)
            model = null;
        CPU cpu = new CPU(model, clocks, socket, memType);

        scan.nextLine(); // skip new line
        model = scan.nextLine();
        socket = scan.nextInt();
        memType = scan.nextInt();
        if (model.length() == 0 && socket % 2 == 0)
            model = null;
        MainBoard mb = new MainBoard(model, socket, memType)    ;

        Computer com = new Computer(cpu, mb);
        com.printInfo();
    }
}