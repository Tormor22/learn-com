
import java.util.Scanner;

public class Astra {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String name = sc.nextLine();
        String read = sc.nextLine();
        String text = sc.nextLine();
        int len = text.length();
        if (name.equalsIgnoreCase(read)
                && !name.equalsIgnoreCase("Asta")
                && !read.equalsIgnoreCase("Asta")) {
            for (int i = 0; i < len; i++) {
                System.out.print(text.charAt(i));
            }
            return;
        }
        if (read.equalsIgnoreCase("Asta")||name.equalsIgnoreCase("Asta")) {
            for (int i = 0; i < len; i++) {
                System.out.print((char) (text.charAt(i) + 1));
            }
        } 
        else {
            for (int i = 0; i < len; i++) {
                System.out.print((char) (text.charAt(i) - 1));
            }

        }
        
    }
}