import java.util.Scanner;

public class Crop2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int r = sc.nextInt();
        int c = sc.nextInt();
 
        int[][] arr = new int[r][c];
        for(int i = 0;i<r;i++){
            for(int f = 0;f<c;f++){
                arr[i][f] = sc.nextInt();
            }
        }

        int t_r = sc.nextInt();
        int t_c = sc.nextInt();
        int w = sc.nextInt();
        int h = sc.nextInt();

        if(t_r <0 || t_r > r || t_c < 0 || t_c > c){
            System.out.println("invalid");
        }
            
        int h_w = w/2;
        int h_h = h/2;

        int r_start = t_r - h_w ;
        int r_stop = t_r + h_w;
        int c_start = t_c - h_h;
        int c_stop = t_c + h_h;

            if(r_start < 0) r_start = 0;
            if(r_stop >= t_r) r_stop = r-1;
            if(c_start < 0) c_start = 0;
            if(c_stop >= t_c ) c_stop = c-1;

            for(int i = r_start;i <= r_stop;i++){
                for(int k  = c_start ; k <= c_stop;k++){
                    System.out.print(arr[i][k]+" ");
                }
                System.out.println();
        }
    }
}
