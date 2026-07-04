
import java.util.Scanner;

class Tank {

    int width;
    int length;
    int height;
    int volume = 0;
    int capacity;

    public Tank(int width, int length, int height) {
        this.width = width;
        this.length = length;
        this.height = height;
        this.capacity = width*length*height;
    }

    public int fill(int fill) {
        if(volume + fill <= capacity){
            volume += fill;
            return volume;
        }else{
            System.out.println("Cannot fill the tank");
            return -1;
        }
    }
}

public class Watertank {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int width = scan.nextInt();
        int length = scan.nextInt();
        int height = scan.nextInt();
        Tank tank =  new Tank(width,length,height);
        for (int i = 0; i < 5; ++i) {
            int amount = scan.nextInt();
            System.out.println(tank.fill(amount));
        }
    }
}
