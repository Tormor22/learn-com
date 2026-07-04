import java.util.Scanner;

public class Wordstat {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
    
        int n = sc.nextInt();
        int[] arr = new int[27];
        int num = 0;
        for(int i = 0;i<n;i++){
            String text = sc.next();
            char first = text.charAt(0);
            num = first-64;
            arr[num]++;

        }
        for(int i = 0;i<=26;i++){
            char al = (char)('@'+i);

            if(arr[i]!=0){
              System.out.println(al +" "+ arr[i]);  
            }
        }
        
    
    }}