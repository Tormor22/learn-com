
import java.util.Scanner;

public class Battleship2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int r = sc.nextInt();
        int c = sc.nextInt();
        int err = 0;
        int suc = 0;

        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            int a = sc.nextInt();
            int b = sc.nextInt();

            if (a > r || b > c || a <= 0 || b <= 0) {
                err++;
            } else {
                suc++;
            }
        }
        System.out.println(suc);
        System.out.println(err);

        sc.close();
    }
}
