
import java.util.Scanner;

public class Wordstat2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[27];
        int[] brr = new int[27];
        int[] crr = new int[27];
        int len = 0;
        int num = 0;
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            String text = sc.next();
            char first = text.charAt(0);
            num = first - 64;
            len = text.length();
            arr[num]++;
            brr[num] = Math.max(brr[num], len);
            if (crr[num] == 0) {
                crr[num] = len;
            } else {
                crr[num] = Math.min(crr[num], len);
            }
        }
        for (int i = 0; i <= 26; i++) {
            char al = (char) ('@' + i);

            if (arr[i] != 0) {
                System.out.println(al + " " + crr[i] + " " + brr[i]);
            }
        }
    }
}
