import java.util.Scanner;

class PokiStats {
    int[] hps = new int[6];
    int[] attks = new int[6];
    int[] defends = new int[6];

    PokiStats(int[] hps, int[] attks, int[] defends) {
        this.hps = new int[6];
        this.attks = new int[6];
        this.defends = new int[6];

        for (int i = 1; i <= 5; i++) {
            this.hps[i] = hps[i];
            this.attks[i] = attks[i];
            this.defends[i] = defends[i];
        }
    }
}

class Pokimon {
    PokiStats poki;
    String name;
    int level;
    int energy;

    Pokimon(PokiStats poki, String name, int level) {
        this.poki = poki;
        this.name = name;
        this.level = level;
        this.energy = poki.hps[level];
    }

    int attack() {
        return poki.attks[level];
    }

    int defend() {
        return poki.defends[level];
    }
}

class WaterPokimon extends Pokimon {
    WaterPokimon(PokiStats poki, String name, int level) {
        super(poki, name, level);
    }

    int attack(WaterPokimon opponent) {
        return attack();
    }

    int attack(FirePokimon opponent) {
        return attack() * 2; 
    }

    int attack(ElectricPokimon opponent) {
        return attack();
    }
}

class FirePokimon extends Pokimon {
    FirePokimon(PokiStats poki, String name, int level) {
        super(poki, name, level);
    }

    int attack(WaterPokimon opponent) {
        return attack(); 
    }

    int attack(FirePokimon opponent) {
        return attack(); 
    }

    int attack(ElectricPokimon opponent) {
        return attack() * 2;
    }
}


class ElectricPokimon extends Pokimon {
    ElectricPokimon(PokiStats poki, String name, int level) {
        super(poki, name, level);
    }

    int attack(WaterPokimon opponent) {
        return attack() * 2;
    }

    int attack(FirePokimon opponent) {
        return attack(); 
    }

    int attack(ElectricPokimon opponent) {
        return attack();
    }
}

// Do not modify the code below this line.
public class Pokimon3 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int[] hps = new int[6];
        int[] attks = new int[6];
        int[] defends = new int[6];
        WaterPokimon water = null;
        FirePokimon fire = null;
        ElectricPokimon electric = null;
        // Read PokiStats
        for (int t = 1; t <= 3; ++t) {
            for (int level = 1; level <= 5; ++level)
                hps[level] = scan.nextInt();
            for (int level = 1; level <= 5; ++level)
                attks[level] = scan.nextInt();
            for (int level = 1; level <= 5; ++level)
                defends[level] = scan.nextInt();
            PokiStats stats = new PokiStats(hps, attks, defends);
            // Name, level and object creation
            String name = scan.next();
            int level = scan.nextInt();
            if (t == 1)
                water = new WaterPokimon(stats, name, level);
            else if (t == 2)
                fire = new FirePokimon(stats, name, level);
            else if (t == 3)
                electric = new ElectricPokimon(stats, name, level);
        }

        // Write output
        System.out.println(water.attack(water) + " " +
                water.attack(fire) + " " +
                water.attack(electric));
        System.out.println(fire.attack(water) + " " +
                fire.attack(fire) + " " + fire.attack(electric));
        System.out.println(electric.attack(water) + " "
                + electric.attack(fire) + " "
                + electric.attack(electric));
    }
}