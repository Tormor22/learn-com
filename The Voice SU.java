import java.util.Scanner;

public class TheVoiceSu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int n = sc.nextInt();
        int k = sc.nextInt();
        int t1 = 0;
        int t2 = 0;
        for(int i = 1;i<=n;i++){
            int gen = sc.nextInt();
            int sc1 = sc.nextInt();
            int sc2 = sc.nextInt();

            if(t1 < k && t2 < k){
                if(sc1 == sc2){
                    System.out.println(i,gen);
                }
                else{
                    if(gen == 1){
                    if(sc1 >= 9 && sc2 >= 9){
                    System.out.println(i,"1");
                    t1++;
            }}
                else if(gen == 2){
                    if(sc1 >= 9 && sc2 >= 9){
                    System.out.println(i,"2");
                    t2++;
            }}
                }
                
        }
    }
}}