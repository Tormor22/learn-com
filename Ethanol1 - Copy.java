
import java.util.Scanner;

class Ethanol{
    int persen;
    int ethanol;
    int use_e ;

    public void Etha(int per,int ml,int use){
        this.persen = per;
        this.ethanol = ml;
        this.use_e = use;
    }

    public void printInfo(){
        int use = (ethanol-use_e);
        if(use <0) use = 0;
        System.out.println("Ethanol " + persen + "% " + "(" + use + "ml./" + ethanol + "ml.)");
    }
}

public class Ethanol1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int ml = sc.nextInt();
        int use = sc.nextInt();
        Ethanol ethanol = new Ethanol();
        ethanol.Etha(num, ml, use);
        ethanol.printInfo();
    }
}
