
import java.util.Scanner;

public class StringCut {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String text = sc.nextLine();
        char th = sc.next().charAt(0);
        int num = 0 ;
        boolean Isfound = false;
        boolean target = false;

        for(int i = 0;i<text.length();i++){
            if(text.charAt(i)==th){
                Isfound = true;
                if(i > num){
                 System.out.println(text.substring(num,i));    
                 target = true;
                }num = i+1;
            }
        }
        if(target){
            System.out.println(text.substring(num,text.length()));  
        }

        if(!Isfound){
            System.out.println("no target character found");
        }
        else if(!target){
            System.out.println("no output");
        }
        sc.close();
    }

}
