import java.util.Scanner;
public class Textinbac {

    public static  void Backet(String msg){
        int Start = -1;
        char last = '}';
        int not = 0;
        for(int i = 0;i<msg.length();i++){
            
            String sub = "";
            char sum = msg.charAt(i);

                if (sum == '{') {
                    Start = i;
                }
                if (sum == '}') {
                    if (Start != -1) {
                        sub = msg.substring(Start + 1, i);
                    }
                }

                if (sub.length() > 0) {
                    if (sub.lastIndexOf(last) != -1) {
                        continue;
                    }else{
                        System.out.println(sub);
                        not = 1;
                    }
                }
            }
            if(not == 0){
                System.out.println("not found");
            }
        }
    
   public static void main(String[] var0) {
      Scanner sc = new Scanner(System.in);
        String msg = sc.next();
        Backet(msg);
}
}