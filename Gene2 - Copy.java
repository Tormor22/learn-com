
import java.util.Scanner;

public class Gene2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String text = sc.nextLine();
        int len = text.length();
        String oc = "UAA";
        String am = "UAG";
        String op = "UGA";

        for (int i = 0; i < len; i++) {
            char t1 = text.charAt(i);

            if (t1 == '<') {

                String re = text.substring(i + 1, i + 4);

                if (re.equals(oc)) {
                    System.out.print("ochre");
                } else if (re.equals(am)) {
                    System.out.print("amber");
                } else if (re.equals(op)) {
                    System.out.print("opal");
                } else {
                    System.out.print("unknown");
                }
                i = i + 4;
            } else {
                System.out.print(text.charAt(i));
            }

        }

    }
}
