import java.util.Scanner;

class Food {
    String foodName;
    String mel;
    int w1;
    int sum ;

    public void addContent( String content1,int w1,int sum){
        this.mel = this.mel + " " + content1;
        this.w1 += w1;
		this.sum += sum;
    }
	public void printInfo(){
		System.out.println(foodName);
		System.out.println(w1+ " "+ sum);
		System.out.println(mel+" ");
	}
    
}

public class FoodContents2 {
    public static void main(String[] args) {
    	Scanner scan = new Scanner(System.in);
    	String foodName = scan.next();
    	String content1 = scan.next();
    	int w1 = scan.nextInt();
        int num = scan.nextInt();
		int sum = 0;
    
		Food food = new Food();
		food.foodName = foodName;
		food.w1 = w1;
		food.mel = content1;
		food.sum = w1*num;
    	
    	int q = scan.nextInt();
		    
	    while(q != 0) {
    	    
	        if(q == 1) {
				food.printInfo();
        		// เรียกเมธอด printInfo ให้หน่อย
	        } 
    	    else if(q == 2) {
				
				content1 = scan.next();
				w1 = scan.nextInt();
                num = scan.nextInt();
				sum = w1*num;
				food.addContent(content1,w1,sum);

    		    // ทาอะไรสักอย่าง ที่แน่ ๆ ต้องมีการเรียก addContent
    	    }
    	    q = scan.nextInt();
	    }
}
}