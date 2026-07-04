
import java.util.Scanner;

public class Charlotto {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] arr = new String[12 + 1];
        int[] brr = new int[6 + 1];
        String[] cor = new String[6 + 1];

        int num = 0;

        for (int i = 0; i < 12; i++) {
            arr[i] = sc.next();
        }
        for (int i = 0; i < 6; i++) {
            cor[i] = sc.next();
        }
        for (int j = 0; j < 12; j++) {
            for (int i = 0; i < 6; i++) {

                if (arr[j].equals(cor[i])) {
                    brr[i]++;
                    num++;
                }
            }
        }
        for (int i = 0; i < 6; i++) {
            System.out.print(brr[i] + " ");
        }
        System.out.println("\n" + num);

    }
}
