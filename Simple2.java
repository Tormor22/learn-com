
import java.util.Scanner;

public class Simple2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int player = sc.nextInt();
        int[] arr = new int[5+1];
        int[] brr = new int[10+1];
        int r = 0, pair = 0,trip = 0,four = 0,num=0;
        int ans1=0,g1=0,g2=0;
        int s1 = 0,s2=0;
        for(int i = 0;i<10;i++){
            brr[i] = 0;
        }
        for(int i = 0;i<player;i++){
            for(int j = 0;j<5;j++){
                int m = sc.nextInt();
                arr[j] = m;
            }
            for(int j=0;j<5;j++){
                for(int k=j+1;k<5;k++){
                    if(arr[k]==arr[j]&&arr[k]> Integer.MIN_VALUE){
                        arr[k]= Integer.MIN_VALUE;
                        brr[arr[j]]++;
                    }
                }
            }
            for(int j=0;j<10;j++){
                //System.out.printf("%d ",brr[j]);
                if(brr[j] == 0){
                    r++;
                }
                else if(brr[j]==2){
                    ans1=j;
                    trip=brr[j];
                }
                else if(brr[j]==3){
                    ans1=j;
                    four=brr[j];
                }
                else if(brr[j]==1){
                    pair = 1;
                    num++;
                    if(num==1){
                        g1=j;
                    }
                    else if(num==2){
                        g2=j;
                    }
                }  
                brr[j]=0;
            }
            
            if(r ==10){
                System.out.println("No Combination ");
            }
            else if(pair == 1){
                if(num == 1){
                    System.out.println("One Pair of "+ g1);
                }
                else if(num == 2){
                    for(int j = 0;j<5;j++){
                        if(arr[j]==g1){
                            s1 = j;
                        }
                        else if(arr[j]==g2){
                            s2 = j;
                        }
                    }
                    if(s1<s2){
                        System.out.println("Two Pair of "+ g1 + " and " +g2);
                    }
                    else {
                        System.err.println("Two Pair of "+ g2 + " and " + g1);
                    }
                }
                num = 0;
            }
            else if(trip == 2){
                System.out.println("Triple of "+ ans1);
            }
            
            else if(four == 3){
                System.out.println("Four of a Kind of "+ ans1);
            }
            r = 0;
            trip = 0;
            four = 0;
            pair = 0 ;
        }
        sc.close();
    }
}
