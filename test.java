import java.util.Scanner;

public class test {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int n = sc.nextInt();

        int[] oo = new int[n+1];
        int[] arr = new int[n+1];
        for(int i = 0;i<n;i++){
            int t = sc.nextInt();
            arr[i] = t;
        }
        for(int i = 0;i<n;i++){
            for(int l = 1;l<n;l++){
                if(arr[i] != arr[l]){
                 System.out.print(arr[i]+" ");    
                 break; 
                }
            }
        }
    }
}
