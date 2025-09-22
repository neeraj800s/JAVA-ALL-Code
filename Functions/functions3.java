package Functions;
import java.util.*;
public class functions3 {
    public static int product(int a,int b){
        // int multiply = a*b;
        return a*b;
    }
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("enter first number:");
        int a = scan.nextInt();
        System.out.print("entert second number:");
        int b = scan.nextInt();

        int multiply = product(a, b);
        System.out.print("the multiply of a and b is:"+multiply);
    }
}
