
import java.util.Scanner;

public class Charwatch2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char s1 = sc.next().charAt(0);
        char s2 = sc.next().charAt(0);
        char s3 = sc.next().charAt(0);

        int num = sc.nextInt();
        String[] text = new String[num];
        int[] len = new int[num];

        for (int i = 0; i < num; i++) {
            text[i] = sc.next();
            len[i] = text[i].length();
        }

        int n = sc.nextInt();

        int ans1 = 0;
        int ans2 = 0;
        int ans3 = 0;

        int[] idx = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            idx[i] = sc.nextInt();
        }

        for (int f = 0; f < num; f++) {
            for (int i = 1; i <= n; i++) {
                if (idx[i] <= 0 || idx[i] > len[f]) {
                    continue;
                }
                char c = text[f].charAt(idx[i] - 1);
                if (c == s1) {
                    ans1++;
                } else if (c == s2) {
                    ans2++;
                } else if (c == s3) {
                    ans3++;
                }
            }
        }

        System.out.println(ans1);
        System.out.println(ans2);
        System.out.println(ans3);

        sc.close();
    }
}
