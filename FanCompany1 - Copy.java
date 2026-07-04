
import java.util.Scanner;

class Blade{
 int size;
 int number;
 int angle;
 double hp;
 boolean valid = false;

 Blade(int size,int number,int angle,double hp){
    this.size = size;
    this.number = number;
    this.angle = angle;
    this.hp = hp;
 }

 void printInfo(){
    int n = 0;
    if(size % 2 ==0 && size >= 16 && size <=24 ) n ++;
    else {
        valid = false;
        System.out.println("invalid size"); 
    }

    if(number >= 3 && number <= 5 ) n ++;
    else {
        valid = false;
        System.out.println("invalid number of blades"); 
    }

    if(angle == 27 || angle == 30 || angle ==33 ) n ++;
    else {
        valid = false;
        System.out.println("invalid angle"); 
    }

    if(hp > 0) n ++;
    else {
        valid = false;
        System.out.println("invalid horsepower"); 
    }
    if(n == 4){
        valid = true;
    }

    System.out.println(size+" "+number+" "+angle+" "+hp+" "+valid);
 }
}
class FanCompany1{
    public static void main(String[] args) {
     Scanner scan = new Scanner(System.in);
     int size = scan.nextInt();
     int numb = scan.nextInt();
     int angle = scan.nextInt();
     double hp = scan.nextDouble();
     Blade ablade = new Blade(size, numb, angle, hp);
    ablade.printInfo();
    }
     

}