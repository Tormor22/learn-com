
import java.util.Scanner;

public class TheVoiceSU {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int k = sc.nextInt();
        int t1 = 0;
        int t2 = 0;
        for (int i = 1; i <= n; i++) {
            int gen = sc.nextInt();
            int sc1 = sc.nextInt();
            int sc2 = sc.nextInt();

            if (gen == 1) {
                if (sc1 > 8 && t1 < k) {
                    System.out.println(i + " 1");
                    t1++;
                } else if (sc2 > 8 && t2 < k) {
                    System.out.println(i + " 2");
                    t2++;
                } else if (sc1 == sc2 && t1 != k && sc1 > 8 && sc2 > 8) {
                    System.out.println(i + " 1");
                    t1++;
                }

            } else if (gen == 2) {
                if (sc2 > 8 && t2 < k) {
                    System.out.println(i + " 2");
                    t2++;
                } else if (sc1 > 8 && t1 < k) {
                    System.out.println(i + " 1");
                    t1++;
                } else if (sc1 == sc2 && t2 != k && sc1 > 8 && sc2 > 8) {
                    System.out.println(i + " 2");
                    t2++;
                }
            }

        }
    }
}