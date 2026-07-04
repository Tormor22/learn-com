import java.util.Scanner;

public class BracketChecking{

    public static boolean CheckBracket (String s){

        int p0 = s.indexOf("{");
        int p1 = s.lastIndexOf("}");

        
        if(p0 == -1 && p1 == -1){
            return true;
        }
        if(p0 == -1 || p1 == -1){
            return false;
        }
        int start = Math.min(p0,p1);
        int end = Math.max(p0,p1);

        String s0 = s.substring(0,start);
        String s1 = s.substring(start+1,end);
        String s2 = "";

        if(end+1 < s.length()){
            s2 = s.substring(end+1);
        }


        return CheckBracket(s0+s1+s2);
    }

    public static void main (String[] args){
        Scanner in = new Scanner(System.in);
        String str = in.nextLine();
        System.out.println(CheckBracket(str));
    }
}