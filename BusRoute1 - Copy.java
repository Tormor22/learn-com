
import java.util.Scanner;

class Route {

    String[] name;
    int[] dis;

    public Route(String[] name, int[] far) {
        this.name = name;
        this.dis = far;
    }

    public void getTripInfo(int start, int end) {
        if (start < 1 || end > name.length || start >= end) {
            System.out.println("invalid number");
            return;
        }
        int tripDistance = 0;
        for (int i = start; i < end; i++) {
            tripDistance += dis[i];
        }
        System.out.println(name[start - 1] + " " + name[end - 1] + " " + tripDistance);

    }
}

public class BusRoute1 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String[] Station = new String[n];
        int[] far = new int[n];
        int sum = 0;
        for (int i = 0; i < n; ++i) {
            Station[i] = sc.next();
            far[i] = sc.nextInt();
        }

        Route f = new Route(Station, far); // Create a Route object here.
        int k = sc.nextInt();
        for (int i = 0; i < k; i++) {
            int start = sc.nextInt();
            int stop = sc.nextInt();
            f.getTripInfo(start, stop);
        }

    }

}
