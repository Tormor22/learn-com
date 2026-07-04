
import java.util.Scanner;

public class Stringmerge {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String t1 = sc.nextLine();
        String t2 = sc.nextLine();
        int k = sc.nextInt();

        int len = Math.min(t1.length(), t2.length());

        for (int i = 0; i < len; i++) {

            if (Character.isUpperCase(t1.charAt(i)) && Character.isLowerCase(t2.charAt(i))) {
                System.out.print(t1.charAt(i));
            } else if (Character.isUpperCase(t2.charAt(i)) && Character.isLowerCase(t1.charAt(i))) {
                System.out.print(t2.charAt(i));
            } else {
                if (k == 1) {
                    System.out.print(t1.charAt(i));
                } else if (k == 2) {
                    System.out.print(t2.charAt(i));
                }
            }

        }
    }
}
