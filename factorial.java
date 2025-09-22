import java.util.*;
public class factorial {
    public static void fact(int n){
        if(n<0){
            System.out.print("invalid number");
            return;
        }
        int fact = 1;
        for(int i=n;i>=1;i--){
            fact*=i;
        }
        System.out.print(fact);
    }
    public static void main(String args[]){
        Scanner scan = new Scanner(System.in);
        System.out.print("enter the number:");
        int num = scan.nextInt();
        fact(num);
    }
}
