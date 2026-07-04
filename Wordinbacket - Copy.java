
import java.util.Scanner;

public class Wordinbacket {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String msg = sc.next();

        int Start = -1;
        String last = "}";
        int not = 0;

        for (int i = 0; i < msg.length(); i++) {
            char s = msg.charAt(i);
            String sub = "";
            if (s == '{') {
                Start = i;
            }
            if (s == '}') {
                if (Start != -1) {
                    sub = msg.substring(Start + 1, i);
                }
            }
            if (sub.length() > 0) {
                if (sub.lastIndexOf(last) != -1) {
                    continue;
                } else {
                    System.out.println(sub);
                    not = 1;
                }
            }
        }
        if (not != 1) {
            System.out.println("not found");
            not = 0;
        }
    }
}
