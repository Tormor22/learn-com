import java.util.Scanner;

public class Operselect {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] arr = new int[3];
        
        for(int i = 0;i<3;i++){
            arr[i] = sc.nextInt();
        }
        int ans = 0;

        if(arr[2] == 1){
            ans = arr[0]+arr[1];
            System.out.println(ans);
        }
        else if(arr[2] == 2){
            ans = arr[0]-arr[1];
            System.out.println(ans);
        }
        else if(arr[2] == 3){
            ans = arr[0]*arr[1];
            System.out.println(ans);
        }
        else if(arr[2] == 4){
            if(arr[1] == 0){
                System.out.println("cannot divide by zero");
            }else{
               ans = arr[0]/arr[1];
            System.out.println(ans); 
            }
            
        }
        else if(arr[2] == 5){
            if(arr[1] == 0){
                System.out.println("cannot divide by zero");
            }else{
               ans = arr[0]%arr[1];
            System.out.println(ans); 
            }
        }
        
        
    }
}