
import java.util.Scanner;

public class Neogun {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n + 1];
        int[] brr = new int[n + 1];

        int x = 0, y = 0;
        int count = 0;
        int u = 0;
        int max = Integer.MIN_VALUE;
        for (int i = 1; i <= n; i++) {
            arr[i] = sc.nextInt();
            brr[i] = 0;
        }

        int k = sc.nextInt();

        for (int i = 1; i <= k; i++) {
            x = sc.nextInt();
            y = sc.nextInt();
            if (x <= n && x > 0) {
                for (int j = x; j >= 0; j--) {
                    if (y == 0 || x == 0) {
                        break;
                    } else if (y > 0) {
                        arr[j] -= y;
                        brr[j] += y;
                        if ( x > 1 && y > 1) {
                            u++;
                        }
                        x--;
                        y--;
                    }
                }
                count++;
            } else {
                System.out.println("Not valid");
            }

            x = 0;
            y = 0;
        }
        int ans = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            if (brr[i] > max) {
                max = brr[i];
            }
            System.out.print(arr[i] + " ");
        }
        System.out.println(" ");
        if (ans == 1) {
            System.out.println(count);
            System.out.println(u); 
        }
        if (ans == 2) {
            for (int i = 1; i <= n; i++) {
                if (brr[i] == max) {
                    System.out.print(i + " ");
                }
            }
        }
        sc.close();
    }
}
