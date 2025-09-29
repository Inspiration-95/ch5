import java.util.Scanner;
import java.util.Random;

public class e7{
    public static void main(String[] args){
        Scanner in=new Scanner(System.in);
        System.out.println("side 1?");
        int a = in.nextInt();
        
        System.out.println("side 2?");
        int b = in.nextInt();
        
        System.out.println("side 3?");
        int c = in.nextInt();
        
        if(a<=0 || b<=0 || c<=0){
            System.out.println("error:0 or negative number");
        }else if(a+b<c || a+c<b || b+c<a){
            System.out.println("cannot form triangle");
        }else{
            System.out.println("can form triangle");
        }
    }
}