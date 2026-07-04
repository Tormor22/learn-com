
import java.util.Scanner;

public class Stringinject {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String text = sc.next();

        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            String so = sc.next();
            String t = sc.next();
            int co = sc.nextInt();
            int idx;

            if(Character.isDigit(so.charAt(0))){
                idx = Integer.parseInt(so);
            }
            else{
                idx = text.indexOf(so);
            }

            String sub = text.substring(0, idx);
            

             if (co == 0) {
                String sub2 = text.substring(idx,text.length());
                text = sub + t + sub2;
            } else {
                if (idx == text.length() - 1) {
                    text = sub + t;
                } else {
                    String sub2 = text.substring(idx + t.length());
                    text = sub + t + sub2;
                }
            } 
            System.out.println(text);
        }
    }
}
