
import java.util.Scanner;

class Motor {

    double V, I, effa;

    Motor(double V, double I, double eff) {
        this.V = V;
        this.I = I;
        this.effa = eff/100;
    }

    Motor(double I, double eff){
       V = 220;
       this.I = I;
       effa = (eff / 100);
    }

    double horsepower() {
        double hp;
        hp =  (V * I * effa) / 746;
        return  hp;
    }

    void printInfo() {
        double hp =  horsepower();
        System.out.println(V + " " + I + " " + effa + " "
                + String.format("%.2f", hp));

    }
}

public class FanCompany2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double v = sc.nextDouble();
        double i = sc.nextDouble();
        double eff = sc.nextDouble();
        Motor motor = null;
        if (v == 220) {
            motor = new Motor(i,eff);
        } else {
            motor = new Motor(v, i, eff);
        }
        motor.printInfo();
    }
}
