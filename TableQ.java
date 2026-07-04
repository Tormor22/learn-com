
import java.util.Scanner;

public class TableQ {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int r = sc.nextInt();
        int c = sc.nextInt();
        int[][] arr = new int[r + 1][c + 1];

        for (int i = 1; i <= r; i++) {
            for (int j = 1; j <= c; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        int a = sc.nextInt();
        int b = sc.nextInt();
        int p = sc.nextInt();
        int q = sc.nextInt();

        if (a < 0) {
            a = 1;
        }
        if (p < 0) {
            p = 1;
        }
        if (q > c) {
            q = c;
        }
        if (b > r) {
            b = r;
        }
        for (int i = a; i <= b; i++) {
            for (int j = p; j <= q; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();

        }
    }

}
