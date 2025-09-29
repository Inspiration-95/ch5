
import java.util.Scanner;
import java.util.Random;

public class e6{
    public static void main(String[] args){
        Scanner in=new Scanner(System.in);
        System.out.println("a?");
        int a = in.nextInt();
        
        System.out.println("b?");
        int b = in.nextInt();
        
        System.out.println("c?");
        int c = in.nextInt();
        
        if(b*b-4*a*c<0){
            System.out.println("error:no solution");
        }else if(a==0){
            System.out.println("solution:"+(double)(-c/b));
        }else{
            double s1=(double)((-b+Math.sqrt(b*b-4*a*c))/(2*a));
            double s2=(double)((-b-Math.sqrt(b*b-4*a*c))/(2*a));
            
            if(s1==s2){
                System.out.println("solution:"+s1);
            }else{
                System.out.println("solution1:"+s1);
                System.out.println("solution2:"+s2);
            }
        }
    }
}