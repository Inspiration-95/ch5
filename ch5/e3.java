import java.util.Scanner;
import java.util.Random;

public class e3{
    public static void main(String[] args){
        Scanner in=new Scanner(System.in);
        System.out.println("a?");
        int a = in.nextInt();
        
        System.out.println("b?");
        int b = in.nextInt();
        
        System.out.println("c?");
        int c = in.nextInt();
        
        System.out.println("n?");
        int n = in.nextInt();
        
        boolean y=  Math.pow(a,n)+Math.pow(b,n)==Math.pow(c,n);
        
        if (y && n>2){
            System.out.println("Holy smokes, Fermat was wrong!");
        }else{
            System.out.println("No, that doesn’t work.");
        }
    }
}