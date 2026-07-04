
import java.util.Scanner;

public class Triple2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int rol = sc.nextInt();
        int col = sc.nextInt();
        int[][] arr = new int[rol + 1][col + 1];

        for (int i = 0; i < rol; i++) {
            for (int j = 0; j < col; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        int max = -999;
        int min = 9999;
        int s = -999;
        int target = sc.nextInt();
        for (int i = 0; i < rol; i++) {
            for (int j = 0; j < col - 2; j++) {
                if (arr[i][j] == target
                        && arr[i][j] == arr[i][j + 1]
                        && arr[i][j] == arr[i][j + 2]) {
                    if (j < min) {
                        min = j;
                    }
                    if (j > max) {
                        max = j;
                    }
                }

            }
            if (max == s) {
                System.out.println("0");
            } else {
                System.out.print((min + 1) + " " + (max + 1) + "\n");
            }
            max = -999;
            min = 9999;
        }
    }

}
