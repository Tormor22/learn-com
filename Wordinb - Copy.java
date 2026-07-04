import java.util.Scanner;

public class Wordinb {
    public static String[] Backet(String msg){
    int start = -1;
    int s = 0;
    int count = 0;
    char last = '}';
    String[] arr = new String[100];

    for(int i = 0; i < msg.length(); i++){
        char c = msg.charAt(i);
        String sub = "";
        if(c == '{'){
            start = i;
        }
        if(c == '}' && start != -1){
            sub = msg.substring(start + 1, i);
            count++;
        }
        if (sub.length() > 0) {
            if (sub.lastIndexOf(last) != -1) {
                continue;
            }else{
                arr[s] = sub;
                s++; 
                    }
                }
            }
            return arr;
}

    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    String msg = sc.next();
    int not = 0;

    String[] result = Backet(msg);
    
        for(int i = 0 ; i < result.length ; i++){
            if(result[i]!=null) System.out.println(result[i]);
            else not++;
        }
    if(not == 100) {
        System.out.println("not found");
        }
    }
}

