
import java.util.Scanner;

public class Signaltower {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int r = sc.nextInt();
        int c = sc.nextInt();
        int[][] arr = new int[r][c];

        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            int row = sc.nextInt();
            int col = sc.nextInt();

            for (int j = row - 1; j <= row + 1; j++) {
                for (int h = col - 1; h <= col + 1; h++) {
                    if (j >= 0 && h >= 0 && j < r && h < c) {
                        arr[j][h]++;
                    } else {
                        continue;
                    }
                }
            }
        }

        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}
