
import java.util.Scanner;

class ContactBook {
    String[] name;
    String[] num;

    public void ContactBoo(String[] name,String[] num){
        this.name = name;
        this.num = num;
    }
    public void getAllContact(){
        for(int i = 0;i<name.length;i++){
            System.out.println(name[i]+" "+num[i]);
        }
    }
    public void getContact(String target){
    for(int i = 0; i < name.length; i++){
        if(name[i].equals(target)){
            System.out.println(num[i]);
            return;
        }
    }
    System.out.println("Invalid contact");
}
    public static boolean onlyDigits(String number){
        int n = 0;
        for(int i =0 ;i<number.length();i++){
            char c = number.charAt(i);
            if(Character.isDigit(c)){
                n++;
            }
        }
        if(n==number.length()){
            return true;
        }else{
            return false;
        }
    }
    public void editNumber(String target, String New_num) {
    boolean found = false;

    for (int i = 0; i < name.length; i++) {
        if (name[i].equals(target)) {
            found = true;

            if (onlyDigits(New_num)
                && New_num.charAt(0) == '0'
                && (New_num.length() == 9 || New_num.length() == 10)) {

                num[i] = New_num;
                System.out.println(name[i] + " new number is " + New_num);
            } else {
                System.out.println("Invalid number");
            }
            return;
        }
    }

    System.out.println("Invalid contact");
}}

public class ContactManager {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String[] text = new String[n];
        String[] num = new String[n];
        for(int i = 0;i<n;i++){
            text[i] = sc.next();
            num[i] = sc.next();
        }
        ContactBook Con = new ContactBook();
        Con.ContactBoo(text, num);
        int nm = sc.nextInt();
        for(int i = 0;i<nm;i++){
            int rule = sc.nextInt();
            if(rule == 1){
                String target = sc.next();
                Con.getContact(target);
            }
            else if(rule == 2){
                String target = sc.next();
                String New_num = sc.next();
                Con.editNumber(target, New_num);
                
            }
            else if(rule == 3){
                Con.getAllContact();
            }
            else {
                System.out.println("Invalid command");
            }
        }
    }
}

