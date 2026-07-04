
import java.util.Scanner;

class Bus {

    String namebus;
    int type;
    private int seat;
    private int count = 0;
    private int rep = 0;

    Bus(String ids, int type, int count) {
        this.namebus = ids;
        this.type = type;
        this.seat = count;
    }

    boolean reserve(int k) {
        if (k > 0 && rep == 0 && count + k <= seat) {
            count += k;
            return true;
        }
        return false;
    }

    void sendToRepair() {
        rep = 1;
    }

    void backToService() {
        rep = 0;
    }

}

public class BusCompany3 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int Q = sc.nextInt();
        sc.nextLine();

        Bus[] bus = new Bus[Q];

        for (int i = 0; i < Q; i++) {
            String id = sc.nextLine();
            int type = sc.nextInt();
            int seat = sc.nextInt();
            sc.nextLine();

            bus[i] = new Bus(id, type, seat);
        }

        int N = sc.nextInt();

        for (int i = 0; i < N; i++) {

            int P = sc.nextInt();
            int K = sc.nextInt();
            int T = sc.nextInt();

            if(P == 1){

                boolean found = false;

                for (int j = 0; j < Q; j++) {

                    if (bus[j].type == T) {

                        if (bus[j].reserve(K)) {
                            System.out.println(bus[j].namebus);
                            found = true;
                            break;
                        }
                    }
                }

                if (!found) {
                    System.out.println("sorry");
                }
            }
            else if(P == 2) bus[T-1].sendToRepair();
            else if(P == 3) bus[T-1].backToService();
        }
    }
}
