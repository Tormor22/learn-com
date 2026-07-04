
import java.util.Scanner;

public class Neogun {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i = 0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        int k = sc.nextInt();
        for(int i = 0;i<k;i++){
            int x = sc.nextInt();
            int y = sc.nextInt();
            arr[x] -=y;
            arr[x--] -= y--;
        }

    }
}
