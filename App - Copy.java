import java.util.Scanner;

public class App {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        
        String text = sc.nextLine();
        String target = sc.nextLine();
        
        boolean Found = false;

        int index =  text.indexOf(target);

        while(index != -1){
            
            Found = true;
            System.out.print(index+1 + " ");
            index = text.indexOf(target,index+1);

        }
        if(!Found){
            System.out.print("string not found");
        }
        sc.close();

    }
}
