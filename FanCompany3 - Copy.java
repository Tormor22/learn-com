
import java.util.Scanner;

class Motor {

    double V, I, effa;

    Motor(double V, double I, double eff) {
        this.V = V;
        this.I = I;
        this.effa = eff / 100;
    }

    Motor(double I, double eff) {
        V = 220;
        this.I = I;
        effa = (eff / 100);
    }

    double horsepower() {
        double hp;
        hp = (V * I * effa) / 746;
        return hp;
    }

    void printInfo() {
        double hp = horsepower();
        System.out.println(V + " " + I + " " + effa + " "
                + String.format("%.2f", hp));

    }
}

class Blade {

    int size;
    int number;
    int angle;
    double hp;
    boolean valid = false;

    Blade(int size, int number, int angle, double hp) {
        this.size = size;
        this.number = number;
        this.angle = angle;
        this.hp = hp;
    }

    void printInfo() {
        int n = 0;
        if (size % 2 == 0 && size >= 16 && size <= 24) {
            n++; 
        }else {
            valid = false;
            System.out.println("invalid size");
        }

        if (number >= 3 && number <= 5) {
            n++; 
        }else {
            valid = false;
            System.out.println("invalid number of blades");
        }

        if (angle == 27 || angle == 30 || angle == 33) {
            n++; 
        }else {
            valid = false;
            System.out.println("invalid angle");
        }

        if (hp > 0) {
            n++; 
        }else {
            valid = false;
            System.out.println("invalid horsepower");
        }
        if (n == 4) {
            valid = true;
        }

        System.out.println(size + " " + number + " " + angle + " " + hp + " " + valid);
    }
}

class ElectricFan {

}

public class FanCompany3 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int size, numb, angle;
        double hp, v, i, eff;
        Blade ablade = null;
        Motor motor = null;
        ElectricFan eFan = null;
        for (int index = 0; index < n; index++) {
            int cmd = sc.nextInt();
            if (cmd == 0) {
                size = sc.nextInt();
                numb = sc.nextInt();
                angle = sc.nextInt();
                hp = sc.nextDouble();
                ablade = new Blade(size, numb, angle, hp);
                v = sc.nextDouble();
                i = sc.nextDouble();
                eff = sc.nextDouble();
                motor = new Motor(v, i, eff);
                eFan = new ElectricFan( ?  ?  ?);
            } else if (cmd == 1) {
                size = sc.nextInt();
                numb = sc.nextInt();
                angle = sc.nextInt();
                hp = sc.nextDouble();
                ablade = new Blade(size, numb, angle, hp);
                eFan.changeBlade(ablade);
            } else if (cmd == 2) {
                v = sc.nextDouble();
                i = sc.nextDouble();
                eff = sc.nextDouble();
                motor = new Motor(v, i, eff);
                eFan.changeMotor(motor);
            }
             ?  ?  ?
            .printInfo();
        }
    }
}
