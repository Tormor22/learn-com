import java.util.Scanner;
class House {
 /*ประกาศตัวแปรระดับคลาส */
 public int w ;
 public int l;
 public int h;
 public int c = 0;
 public int sum = 0;
 public int space  = 0;
    House(int a,int b){
        this.w = a;
        this.l = b;
        space = w*l;
    }
    public void pig(int s){
        this.c += s;
        sum =  c*9;
        space = space - sum;
    }
    public void printPiggies(){
        System.out.println("Piggies " + c + ", Space "+sum);
    }
    public void encourage(){
        System.out.println("Piggy Together STRONG!");
    }
}
public class Piggyhouse {
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
     int w = sc.nextInt();
     int l = sc.nextInt();
     House house = new House(w, l);
     house.encourage();
     int sum = w*l;
 while(true){
 int K = sc.nextInt();
 house.pig(K);
 sum = sum - K*9;
 if(sum<0){
    System.out.println("no space, need a new house");
    break;
 }
 else{
    house.printPiggies();
 }
 }
 }
}