import java.util.Scanner;
import java.util.ArrayList;

class Kaiju {
    private String namekai = "Unknown";
    private String level = "Unknown";
    private int h_kai;
    private int w_kai;
    ArrayList<String> arr = new ArrayList<String>();
    private String descrip = "Unknown";

    public Kaiju() {

    }

    public Kaiju(String name) {
        this.namekai = name;
    }

    public Kaiju(String namekai, String level, int h_kai, int w_kai, String[] power, String des) {
        this.namekai = namekai;
        this.level = level;
        this.h_kai = h_kai;
        this.w_kai = w_kai;
        for (String count : power) {
            this.arr.add(count);
        }
        this.descrip = des;
    }

    public void PrintDetail() {
        System.out.println("Kaiju : " + this.namekai);
        System.out.println("< Category: Category " + this.level + " >");
        if (this.h_kai <= 0) {
            System.out.println("Height: Unknown");
        } else {
            System.out.println("Height: " + this.h_kai+" feet "+"("+this.h_kai/3.2808+" meters)");
        }
        if (this.w_kai <= 0) {
            System.out.println("Weight: Unknown");
        } else {
            System.out.println("Weight: " + this.w_kai+" tons");
        }
        if (this.arr.size() == 0) {
            System.out.println("Power: Unknown");
            
        } else {
            System.out.println("Power: " + "[" + this.arr.size() + "] :");
            for (String i : arr) {
                System.out.println(i + " ");
            }
        }
        System.out.println("Description: "+this.descrip);

    }

}

class Jaeger {
    private String name = "Unknown";
    private String contry = "Unknown";
    private int tag;
    private double height;
    ArrayList<String> pil = new ArrayList<String>();
    ArrayList<String> weapon = new ArrayList<String>();

    public Jaeger() {

    }

    public Jaeger(String name) {
        this.name = name;
    }

    public Jaeger(String namekai, String level, int tag, double height, String[] num, String[] wear) {
        this.name = namekai;
        this.contry = level;
        this.tag = tag;
        this.height = height;

        for (String count : num) {
            this.pil.add(count);
        }
        for (String i : wear) {
            this.weapon.add(i);
        }
    }

    public void PrintDetail() {
        System.out.println("Jaegers : " + this.name);
        System.out.println("< Country of Origin: " + this.contry + " >");
        if (this.tag <= 0) {
            System.out.println("< Mark: Unknown >");
        } else {
            System.out.println("< Mark: Mark-" + this.tag + " >");
        }

        if (this.height <= 0) {
            System.out.println("Height: Unknown");
        } else {
            System.out.println("Height: " + this.height+" meters");
        }

        if (this.pil.size() <= 0) {
            System.out.println("Pilots: Unknown");
        } else {
            System.out.println("Pilots: " + "[" + this.pil.size() + "] :");
            for (String count : pil) {
                System.out.println(count + " ");
            }
        }
        if (this.weapon.size() == 0) {
            System.out.println("Weapons: Unknown");
        } else {
            System.out.println("Weapons: " + "[" + this.weapon.size() + "] :");
            for (String i : weapon) {
                System.out.println(i + " ");
            }
        }
    }

}

public class PacificRim {
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        Jaeger j = null;
        Kaiju k = null;
        int typeK = sc.nextInt();
        if (typeK == 0) {
            k = new Kaiju();
        } else if (typeK == 1) {
            String name = sc.next();
            k = new Kaiju(name);
        } else if (typeK == 2) {
            String name = sc.next();
            String Category = sc.next();
            int Height = sc.nextInt();
            int Weight = sc.nextInt();
            String strp = sc.nextLine();
            strp = sc.nextLine();
            String Power[] = strp.split(",");
            String Description = sc.nextLine();
            k = new Kaiju(name, Category, Height, Weight, Power, Description);
        }
        int typeJ = sc.nextInt();
        if (typeJ == 0) {
            j = new Jaeger();
        } else if (typeJ == 1) {
            String t = sc.nextLine();
            String name = sc.nextLine();
            j = new Jaeger(name);
        } else if (typeJ == 2) {
            String temp = sc.nextLine();
            String name = sc.nextLine();
            String CoO = sc.nextLine();
            int mark = sc.nextInt();
            double h = sc.nextDouble();
            temp = sc.nextLine();
            String str = sc.nextLine();
            String strp[] = str.split(",");
            String str2 = sc.nextLine();
            String strw[] = str2.split(",");
            j = new Jaeger(name, CoO, mark, h, strp, strw);
        }
        System.out.println("====================");
        j.PrintDetail();
        System.out.println("VS");
        k.PrintDetail();
        System.out.println("====================");
    }
}