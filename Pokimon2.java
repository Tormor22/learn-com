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

// Do not modify the code below this line.
public class Pokimon2 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int[] hps = new int[6];
        int[] attks = new int[6];
        int[] defends = new int[6];
        // Read PokiStats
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
        Pokimon mon = new Pokimon(stats, name, level);

        // Write output
        System.out.println(mon.name);
        System.out.println(mon.energy);
        System.out.println(mon.attack());
        System.out.println(mon.defend());
    }
}