import java.util.Scanner;

public class The{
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
        
            if(sc1 >= 8 && sc2 >=8 ){
                if(t1 < k){
                    if(sc1 > 8 && gen == 1&& t1>t2){
                        System.out.printf("here %d 1\n",i);
                        t1++;
                    }
                    else if(t2 < k && sc1 > sc2&& t1<t2){
                        System.out.printf("here %d 1\n",i);
                        t1++;
                    }
                }
                if(t2 < k){
                    if(sc2 >8 && gen == 2 && t2<t1){
                        System.out.printf("here %d 2\n",i);
                        t2++;
                    }
                    else if(t1 < k && sc2 > sc1 && t2<t1){
                        System.out.printf("here %d 2\n",i);
                        t2++;
                }
                } 
        }//if sc1>8
        
        }//loop
    
    }}
        