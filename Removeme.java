
import java.util.Scanner;

public class Removeme {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String text = sc.next();
        int n = sc.nextInt();
        String[] arr = new String[n];

        for (int i = 0; i < n; i++) {
            int mi = sc.nextInt();
            arr[i] = sc.next();
            if (mi == 1) {
                int idx = text.indexOf(arr[i]);
                if (idx != -1) {
                    String sub = text.substring(0, idx);
                    String sub2 = text.substring(idx + arr[i].length(), text.length());
                    text = sub + sub2;
                    System.out.println(sub + sub2);
                } else {
                    System.out.println(text);
                }
            } else if (mi == 2) {
                int idx = text.lastIndexOf(arr[i]);
                if (idx != -1) {
                    String sub = text.substring(0, idx);
                    String sub2 = text.substring(idx + arr[i].length(), text.length());
                    text = sub + sub2;
                    System.out.println(sub + sub2);
                } else {
                    System.out.println(text);
                }
            }
        }
    }
}
