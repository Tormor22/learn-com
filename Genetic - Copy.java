
import java.util.Scanner;

public class Genetic {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String text = sc.nextLine();
        int len = text.length();
        for (int i = 0; i < len; i++) {
            char t1 = text.charAt(i);

            boolean Isstart = (t1 == '<');
            boolean Isend = (t1 == '>');

            if (Isstart) {
                System.out.print(i + " ");
            } else if (Isend) {
                System.out.print(i + "\n");
            }
        }

    }
}
