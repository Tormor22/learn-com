import java.util.Scanner;

class Hero {
    // You can enter your code here, and only here.
    String name;
    int hp;
    int attkType;
    int attkDmg;
    int phyDef;
    int magDef;

    Hero(String name, int hp, int attkType, int attkDmg, int phyDef, int magDef) {
        this.name = name;
        this.attkDmg = attkDmg;
        this.attkType = attkType;
        this.hp = hp;
        this.phyDef = phyDef;
        this.magDef = magDef;
        checkAndWarn();
    }

    boolean checkAndWarn() {
        if (attkDmg >= 0
                && hp >= 0
                && phyDef >= 0
                && magDef >= 0) {
            return true;
        }
        System.out.println("warning: value cannot be negative");
        return false;
    }

    void printInfo() {
        System.out.println("Name: " + name);
        System.out.println("HP: " + hp);
        System.out.print("Attack: " + attkDmg + " ");
        if (attkType == 1) {
            System.out.print("(physical)");
        } else if (attkType == 2) {
            System.out.print("(magical)");
        }
        System.out.println();
        System.out.println("Defense: " + phyDef + " (physical), " + magDef + " (magical)");
        checkAndWarn();
    }
}

public class AoSU1 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String name = scan.next();
        int hp = scan.nextInt();
        int attkType = scan.nextInt();
        int attkDmg = scan.nextInt();
        int phyDef = scan.nextInt();
        int magDef = scan.nextInt();

        Hero hero = new Hero(name, hp, attkType, attkDmg, phyDef, magDef);
        hero.printInfo();
        System.out.println(hero.checkAndWarn());
    }
}