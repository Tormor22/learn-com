
import java.util.Scanner;

public class Keyword {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int N = scan.nextInt();
        String[] word = new String[N];
        int count = 0;
        for (int i = 0; i < N; ++i) {
            String str = scan.next();
            boolean Found = false;
            for (int j = 0; j < count; j++) {
                if (str.equalsIgnoreCase(word[j])) {
                    Found = true;
                    break;
                }

            }
            if (!Found) {
                word[count] = str;
                count++;
            }
        }
        for (int i = 0; i < count; i++) {
            System.out.print(word[i] + " ");
        }
    }
}
