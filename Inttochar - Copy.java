
import java.util.Scanner;

public class Inttochar {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int code = sc.nextInt();

        if (code >= 65 && code <= 93) {
            System.out.println((char) code);
        } else {
            System.out.println("unsupported code");
        }

    }
}
