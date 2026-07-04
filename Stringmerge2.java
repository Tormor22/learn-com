
import java.util.Scanner;

public class Stringmerge2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String t1 = sc.nextLine();
        String t2 = sc.nextLine();
        int len = Math.min(t1.length(), t2.length());
        for (int i = 0; i < len; i++) {
            char s1 = t1.charAt(i);
            char s2 = t2.charAt(i);
            char out;

            boolean s1Upper = Character.isUpperCase(s1);
            boolean s1Lower = Character.isLowerCase(s1);
            boolean s1Digit = Character.isDigit(s1);
            boolean s1Iswong = (s1 == '(' || s1 == ')' || s1 == '{' || s1 == '}');

            boolean s2Upper = Character.isUpperCase(s2);
            boolean s2Lower = Character.isLowerCase(s2);
            boolean s2Digit = Character.isDigit(s2);
            boolean s2Iswong = (s2 == '(' || s2 == ')' || s2 == '{' || s2 == '}');

            if (s1Upper && s2Upper || s1Lower && s2Lower || s1Digit && s2Digit || s1Iswong && s2Iswong) {
                System.out.print(s1);
            } //มากกว่าน้อยกว่า
            else if (s1Upper && s2Lower || s1Lower && s2Upper) {
                out = s1Upper ? s1 : s2;
                System.out.print(out);
            } //ตัวเลข
            else if (s1Digit && Character.isLetter(s2) || s2Digit && Character.isLetter(s1)) {
                out = s1Digit ? s1 : s2;
                System.out.print(out);
            } //{()}
            else if (s1Iswong && Character.isLetter(s2) || s2Iswong && Character.isLetter(s1) || s1Iswong && s2Digit || s2Iswong && s1Digit) {
                out = s1Iswong ? s1 : s2;
                System.out.print(out);
            }
        }
    }
}
