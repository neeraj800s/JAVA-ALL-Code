import java.util.*;
public class conditional {
    public static void main(String[] args){
        Scanner scan  = new Scanner(System.in);
        // int originalpassword = 1234;
        // System.out.println("enetr your password:");
        // int password =  scan.nextInt();
        // if(password==originalpassword){
        //     System.out.println("your account is login successfully");

        // }
        // else{
        //     System.out.println("incorrect password");
        // }
        System.out.println("enter first number:");
        int num1 = scan.nextInt();
        System.out.println("enter second number:");
        int num2 = scan.nextInt();
        System.out.println("which operation you want to perform = + , - , * , /");
        char op = scan.next().charAt(0);
         if(op=='+'){
            int sum = num1 + num2;
            System.out.println(num1+ "+" +num2+" = " +sum );
         }
         else if(op=='-'){
            int sub = num1-num2;
            System.out.println(num1+ "-" +num2+ " = "+sub);
         }
         else if(op=='*'){
              int mult = num1*num2;
              System.out.println(num1+ " * " +num2+ " = " +mult);
         }
         else if(op=='/'){
            int div = num1/num2;
            System.out.println(num1+ "/" +num2+ " = "+div);
         }
         else{
            System.out.println("enter a valid operator");
         }

    }
}
