import java.util.Scanner;

class Component {
    // Enter your code here
    public String model;
    public int socket;
    public int memtype;
    public boolean valid;

    Component(String model, int socket, int mem) {
        this.model = model;
        this.socket = socket;
        this.memtype = mem;
        this.valid = isValidSpec();
    }

    boolean isValidSpec() {
        if (model != null && model.length() > 0
                && socket > 0
                && memtype > 0
                && memtype <= 10) {

            return true;
        }

        return false;

    }

    void printInfo() {
        System.out.println(valid);

        System.out.println(model);
        System.out.println(socket);
        System.out.println(memtype);

    }
}

class CPU2 extends Component {
    // Enter your code here
    int clocks;

    CPU2(String model, int clock, int socket, int mem) {
        super(model, socket, mem);
        this.clocks = clock;
        this.valid = isValidSpec();
    }

    @Override
    boolean isValidSpec() {
        if (model != null
                && model.length() > 0
                && clocks > 0
                && socket > 0
                && memtype > 0
                && memtype <= 10) {

            return true;
        }
        return false;

    }

    @Override
    void printInfo() {
        super.printInfo();
        System.out.println(clocks);
    }
}

class MainBoard2 extends Component {
    MainBoard2(String model, int socket, int mem) {
        super(model, socket, mem);
    }
}

public class ClassJoin {
    // Do not change the main method.
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String model = scan.nextLine();
        int clocks = scan.nextInt();
        int socket = scan.nextInt();
        int memType = scan.nextInt();
        if (model.length() == 0 && socket % 2 == 0)
            model = null;
        Component cpu = new CPU2(model, clocks, socket, memType);
        cpu.printInfo();

        scan.nextLine(); // skip new line character
        model = scan.nextLine();
        socket = scan.nextInt();
        memType = scan.nextInt();
        if (model.length() == 0 && socket % 2 == 0)
            model = null;
        Component mb = new MainBoard2(model, socket, memType);
        mb.printInfo();
    }
}
