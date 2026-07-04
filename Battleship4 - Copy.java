
import java.util.Scanner;

public class Battleship4 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int r = sc.nextInt();
        int c = sc.nextInt();

        int suc = 0;
        int not = 0;
        int sumsuc = 0;
        int sumnot = 0;
        int err = 0;

        int[][] arr = new int[r + 1][c + 1];
        int[][] brr = new int[r + 1][c + 1];

        for (int i = 1; i <= r; i++) {
            for (int j = 1; j <= c; j++) {
                arr[i][j] = sc.nextInt();
                brr[i][j] = arr[i][j];
            }
        }

        int first = 0;
        int last = 0;

        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            int a = sc.nextInt();
            int b = sc.nextInt();

            if (a > r || b > c || a <= 0 || b <= 0) {
                err++;
            } else {
                if (arr[a][b] == 0) {
                    not++;
                    arr[a][b] = 11;
                } else if (arr[a][b] == 11) {
                    sumnot++;
                } else if (arr[a][b] == 1) {
                    suc++;
                    arr[a][b] = 333;
                    brr[a][b] = 0;
                    if (first == 0) {
                        first = i;
                    } else {
                        last = i;
                    }
                } else if (arr[a][b] == 333) {
                    sumsuc++;
                }
            }
        }

        System.out.println(suc);
        System.out.println(not);
        System.out.println(sumsuc);
        System.out.println(sumnot);
        System.out.println(err);

        int flag = 0;

        for (int i = 1; i <= r; i++) {
            for (int j = 1; j <= c; j++) {
                if (brr[i][j] == 1) {
                    flag = 1;
                }
            }
        }

        if (suc == 0) {
            System.out.println("battleship -1");
        } else {

            if (flag != 0) {
                System.out.println("battleship " + (first + 1));
            } else {
                System.out.println("attacker " + (last + 1));
            }
        }
        sc.close();
    }
}
