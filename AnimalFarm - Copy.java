
import java.util.Scanner;

class Animal {
    // TODO: write your code here
    int count;
    String id;
    int maxFood;
    int curFood = 0;

    Animal(int count, String id, int maxFood) {
        this.count = count;
        this.maxFood = maxFood;
        this.id = id;
    }
    void eat(int food) {
        curFood += food;
        if (curFood > maxFood) {
            curFood = maxFood;
        }
    }
    void printInfo() {
        System.out.println(("Animal_" + count) + " " + curFood + "/" + maxFood);
    }
}

class Cow extends Animal {
    Cow(int count, String id, int maxFood) {
        super(count, id, maxFood);
    }
}

class Sheep extends Animal {

    Sheep(int count, String id, int maxFood) {
        super(count, id, 30);
    }
    
    @Override
    public void eat(int food) {
        super.eat(food / 2);
    }

}

public class AnimalFarm {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numAnimals = sc.nextInt();
        int count = 1;
        Animal[] animals = new Animal[numAnimals];
        for (int i = 0; i < numAnimals; ++i) {
            String type = sc.next();
            if (type.equals("Cow")) {
                int maxFood = sc.nextInt();
                animals[i] = new Animal(count, type, maxFood);

            } else if (type.equals("Sheep")) {
                animals[i] = new Sheep(count, type, 30);
                // TODO: write your code here
            } else {
                int maxFood = sc.nextInt();
                animals[i] = new Animal(count, type, maxFood);

            }
            count++;
        }
        // eat
        while (true) {
            int index = sc.nextInt();
            if (index == -1) {
                break;
            }

            int food = sc.nextInt();
            animals[index].eat(food);
            // TODO: write your code here
        }
        // filter
        String report = sc.next();
        // TODO: write your code here
        if (report.equals("All")) {
            for (int i = 0; i < numAnimals; ++i) {
                animals[i].printInfo();
            }
        } else if (report.equals("Cow")) {
            for (int i = 0; i < numAnimals; ++i) {
                if (animals[i].id.equals("Cow")) {
                    animals[i].printInfo();
                }
            }
        } else if (report.equals("Sheep")) {
            for (int i = 0; i < numAnimals; ++i) {
                if (animals[i].id.equals("Sheep")) {
                    animals[i].printInfo();
                }
            }
        } else if (report.equals("Other")) {
            for (int i = 0; i < numAnimals; ++i) {
                if (!animals[i].id.equals("Cow") && !animals[i].id.equals("Sheep")) {
                    animals[i].printInfo();
                }
            }
        }
    }
}