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

        if (!is5MemberTeam(arr))
            return;

        if (!isValid(arr))
            return;

        isBalanced(arr);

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

        if (arr == null || arr.length != 5)
            return false;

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

    boolean isBalanced(Hero[] arr) {

        if (arr == null || arr.length != 5)
            return false;

        boolean carry = false, fighter = false, mage = false, tank = false;

        for (Hero h : arr) {

            if (h instanceof Carry)
                carry = true;
            if (h instanceof Fighter)
                fighter = true;
            if (h instanceof Mage)
                mage = true;
            if (h instanceof Tank)
                tank = true;
        }

        if (carry && fighter && mage && tank) {
            System.out.println("balanced team");
            return true;
        }

        System.out.print("team needs ");

        if (!carry)
            System.out.print("carry ");
        if (!fighter)
            System.out.print("fighter ");
        if (!mage)
            System.out.print("mage ");
        if (!tank)
            System.out.print("tank ");

        System.out.println();

        return false;
    }

}

class Carry extends Hero {
    Carry(String name, int hp, int attkType, int attkDmg, int phyDef, int magDef) {
        super(name, hp, attkType, attkDmg, phyDef, magDef);
    }
}

class Fighter extends Hero {
    Fighter(String name, int hp, int attkType, int attkDmg, int phyDef, int magDef) {
        super(name, hp, attkType, attkDmg, phyDef, magDef);
    }
}

class Mage extends Hero {
    Mage(String name, int hp, int attkType, int attkDmg, int phyDef, int magDef) {
        super(name, hp, attkType, attkDmg, phyDef, magDef);
    }
}

class Tank extends Hero {
    Tank(String name, int hp, int attkType, int attkDmg, int phyDef, int magDef) {
        super(name, hp, attkType, attkDmg, phyDef, magDef);
    }
}

class Support extends Hero {
    Support(String name, int hp, int attkType, int attkDmg, int phyDef, int magDef) {
        super(name, hp, attkType, attkDmg, phyDef, magDef);
    }
}

class Assassin extends Hero {
    Assassin(String name, int hp, int attkType, int attkDmg, int phyDef, int magDef) {
        super(name, hp, attkType, attkDmg, phyDef, magDef);
    }
}

public class AoSU3 {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        int N = scan.nextInt();

        Hero[] members = null;

        if (N > 0) {

            members = new Hero[N];

            for (int i = 0; i < N; ++i) {

                int type = scan.nextInt();
                String name = scan.next();
                int hp = scan.nextInt();
                int attkType = scan.nextInt();
                int attkDmg = scan.nextInt();
                int phyDef = scan.nextInt();
                int magDef = scan.nextInt();

                if (type == 1)
                    members[i] = new Carry(name, hp, attkType, attkDmg, phyDef, magDef);

                else if (type == 2)
                    members[i] = new Fighter(name, hp, attkType, attkDmg, phyDef, magDef);

                else if (type == 3)
                    members[i] = new Mage(name, hp, attkType, attkDmg, phyDef, magDef);

                else if (type == 4)
                    members[i] = new Tank(name, hp, attkType, attkDmg, phyDef, magDef);

                else if (type == 5)
                    members[i] = new Support(name, hp, attkType, attkDmg, phyDef, magDef);

                else if (type == 6)
                    members[i] = new Assassin(name, hp, attkType, attkDmg, phyDef, magDef);

            }
        }

        Team t = new Team(members);

        System.out.println(t.is5MemberTeam(members));
        System.out.println(t.isValid(members));
        System.out.println(t.isBalanced(members));
    }
}