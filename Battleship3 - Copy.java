
import java.util.Scanner;

public class Battleship3 {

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

        for (int i = 1; i <= r; i++) {
            for (int j = 1; j <= c; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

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

    }
}
