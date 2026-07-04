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
}

class Team {

    Hero[] members;

    Team(Hero[] arr) {

        if (!is5MemberTeam(arr)) {
            members = null;
            return;
        }

        if (!isValid(arr)) {
            members = null;
            return;
        }

        members = new Hero[5];
        for (int i = 0; i < 5; i++) {
            members[i] = arr[i];
        }
    }

    boolean is5MemberTeam(Hero[] arr) {

        if (arr == null || arr.length < 5) {
            System.out.println("member is missing");
            return false;
        }

        if (arr.length == 5) {
            System.out.println("full team");
            return true;
        }

        System.out.println("too many members");
        return false;
    }

    boolean isValid(Hero[] arr) {

        if (arr == null || arr.length != 5) {
            return false;
        }

        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i].name.equals(arr[j].name)) {
                    System.out.println("cannot select same hero: " + arr[i].name);
                    return false;
                }
            }
        }

        System.out.println("valid hero selection");
        return true;
    }

}

public class AoSU2 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int N = scan.nextInt();

        Hero[] members = null;

        if (N > 0) {
            members = new Hero[N];
            for (int i = 0; i < N; ++i) {
                String name = scan.next();
                int hp = scan.nextInt();
                int attkType = scan.nextInt();
                int attkDmg = scan.nextInt();
                int phyDef = scan.nextInt();
                int magDef = scan.nextInt();

                members[i] = new Hero(name, hp, attkType,
                        attkDmg, phyDef, magDef);
            }
        }

        Team t = new Team(members);
        System.out.println(t.is5MemberTeam(members));
        System.out.println(t.isValid(members));
    }
}