import java.util.Scanner;

public class Charwatch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char s1 = sc.next().charAt(0);
        char s2 = sc.next().charAt(0); 
        char s3 = sc.next().charAt(0);

        String text = sc.next();        
        int len = text.length();

        int n = sc.nextInt();

        int ans1 = 0;
        int ans2 = 0; 
        int ans3 = 0;
        int ans4 = 0;

        for (int i = 0; i < n; i++) {
            int idx = sc.nextInt();
          
            if (idx <= 0 || idx > len) {
                ans4++;
                continue;
            }

            char c = text.charAt(idx-1);
            
            if (c == s1) ans1++;
            else if (c == s2) ans2++;
            else if (c == s3) ans3++;
        }

        System.out.println(ans1);
        System.out.println(ans2);
        System.out.println(ans3);
        System.out.println(ans4);

        sc.close();
    }
}
