import java.util.Scanner;

public class NoDivideByZero {
    public static void main(String[] args) {
         Scanner scan = new Scanner(System.in);
        double x = scan.nextDouble();
        double y = scan.nextDouble();
        double z = scan.nextDouble();

        if(z!=0){
            double result = (x + y) / z;
            System.out.println(String.format("%.6f", result));
        }
        else{
            System.out.println("Cannot divide by zero");
        }
        
    }
}