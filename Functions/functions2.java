package Functions;
import java.util.*;
public class functions2 {
    public static int calculateSum(int a,int b){
        int sum=a+b;
        return sum;
    }
    public static void main(String args[]){
       Scanner scan = new Scanner(System.in);
       System.out.print("enter first number:");
       int a = scan.nextInt();
       System.out.print("enter second number:");
       int b = scan.nextInt();

      int sum =  calculateSum(a, b);
      System.out.println("the sum of a and b is:"+sum);
    }
}
