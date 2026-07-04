
import java.util.Scanner;

public class Submatch {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String text = sc.next();
        String target = sc.next();

        int num = target.length();

        for (int i = 0; i < num - 2; i++) {
            String sub = target.substring(i, i + 3);

            int index = text.indexOf(sub);

            if (index == -1) {
                System.out.println("No");
            } else {
                System.out.println(index + 1);
            }
        }
        sc.close();
    }
}
