
import java.util.Scanner;

public class BaseConverter {

 String convertBase(int decimal, int base) {
    if(decimal < base){
        return ""+decimal;
    }else{
        return convertBase(decimal/base, base)+(decimal%base);
    }
 }

 public static void main(String[] args) {
 Scanner sc = new Scanner(System.in);
 BaseConverter bc = new BaseConverter();
 int decimal = sc.nextInt();
 int base = sc.nextInt();
 String result = bc.convertBase(decimal, base);
 System.out.println(result);
 }
}
