import java.util.Scanner;

public class Vote{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        
        for (int i = 0; i < n; i++) {
            arr[i]=0;    
        }
        for (int i = 0; i < n; i++) {
            int t = sc.nextInt();
            arr[t]++;    
        }
        for (int j = 0; j < n; j++) {
            
        }
    }}