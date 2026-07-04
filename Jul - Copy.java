import java.util.Scanner;

public class Jul {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String text = sc.nextLine();
        int len = text.length();

        int n = sc.nextInt();

        if(n == 0){
            System.out.println(text);
        }else if (n>0) {
            for(int i = 0 ;i<n;i++){
                System.out.print(text.charAt(i));
            }
        }else{
            for(int i = len-1;i>=0;i--){
                System.out.print(text.charAt(i));
            }
        }
    }
}