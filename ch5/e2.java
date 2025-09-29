import java.util.Scanner;
import java.util.Random;

public class e2{
    public static void main(String[] args){
        Random random = new Random();
        int number=random.nextInt(100)+1;
        
        for (int i=0;i<3;i++){
            Scanner in=new Scanner(System.in);
            System.out.println("Number?");
            int n = in.nextInt();
            
            if (n>number){
                System.out.println("too big");
            }else if(n<number){
                System.out.println("too small");
            }else{
                System.out.println("correct");
                return;
            }
        }
    }
}