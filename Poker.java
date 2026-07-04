import java.util.Scanner;

public class Poker {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int player = scan.nextInt();
        int[]   cards = new int[5];
        int[]   num = new int[10];
        int score = 0;
        int four = 0, three = 0, pair1 = 0, pair2 = 0,two =0;
        int ans = 0,q1 = 0,q2 = 0;
        for(int i = 0 ; i < 10 ; i++){
            num[i] = 0;
        }
        for(int i = 0;i<player;i++){
            for(int j = 0;j<5;j++){
                cards[j] = scan.nextInt();
            }
            for(int j = 0;j<5;j++){
                for(int k = j+1;k<5;k++){
                    if(cards[k] == cards[j]){
                        num[cards[j]]++;
                    }
                }
            }

            for(int l = 0;l<10;l++){
                    //System.out.printf("%d ",num[l]);
                    if(num[l] == 0){
                        score++;
                    }//No Combination
                    else if(num[l] > 3){
                        ans = l;
                        four++;
                    }//4 of a Kind
                    else if(num[l] == 3){
                        ans = l;
                        three++;
                    }
                    else if(num[l] == 1){
                        two++;
                        if(two == 2){
                            pair2 = l;
                        }
                        else if(two == 1){
                            pair1 = l;
                        }
                    }
                    num[l] = 0;
            }
            if(four == 1 || three == 1){
                two = 0;
            }

            if(four == 1){
                System.out.println("Four of a Kind of " + ans);
                
            }

            if(three == 1){
                System.out.println("Triple of " + ans);
                
            }

            if(score == 10){
                System.out.println("No Combination");
                
            }

            if(two == 2){
                for(int j = 0;j<5;j++){
                    if(cards[j] == pair1){
                        q1 = j;
                    }
                    else if(cards[j] == pair2){
                        q2 = j;
                    }
                }
                if(q1 < q2)
                    System.out.println("Two Pair of " + pair1 + " and " + pair2);
                else
                    System.out.println("Two Pair of " + pair2 + " and " + pair1);
            }
            if(two == 1){
                System.out.println("One Pair of " + pair1);
                
            }
    three = 0;
    score = 0;
    two = 0 ;
    four = 0;
    
        }
scan.close();
    }
}