
import java.util.Scanner;

public class Innerline {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String text = sc.next();
        String tar = sc.next();

        int idx = text.indexOf(tar);
        int idx2 = text.indexOf(tar, idx + tar.length());

        String[] texts = new String[5];
        int c = 0;
        while (idx != -1 && idx2 != -1) {
            String msg = text.substring(idx + tar.length(), idx2);
            if (msg.length() == 0) {
                msg = "_";
            }
            texts[c] = msg;

            c++;

            idx = text.indexOf(tar, idx2 + tar.length());
            idx2 = text.indexOf(tar, idx + tar.length());
        }
        System.out.println(c);
        for (int i = 0; i < c; i++) {
            System.out.println((i + 1) + " " + texts[i]);
        }
    }
}
