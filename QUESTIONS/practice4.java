package QUESTIONS;
// import java.nio.channels.Pipe.SourceChannel;
import java.util.*;
// public class practice4 {
//     public static int average(int a,int b,int c){
//         int res = (a+b+c)/3;
//         return res;
//     }
//     public static void main(String[] args) {
//         Scanner scan = new Scanner(System.in);
//         System.out.print("enter first number:");
//         int a=scan.nextInt();
//         System.out.print("enter second number:");
//         int b=scan.nextInt();
//         System.out.print("enter third number:");
//         int c = scan.nextInt();

//         int result = average(a, b, c);
//     System.out.println("the average of a,b and c is:"+result);
//     }
// }


//2.write a function to add all odd number from 1 to n

// public class practice4 {
//     public static int calculateSum(int n){
//         int sum=0;
//      for(int i=1;i<=n;i++){
//           if(i%2 != 0){
//             sum+=i;
//           }
//      }
//      return sum;
//     }
//     public static void main(String[] args) {
//         Scanner scan = new Scanner(System.in);
//         System.out.print("enter the number of n:");
//         int n = scan.nextInt();
//          int result = calculateSum(n);
//          System.out.println(result);
//     }
// }

//3.write a function that takes two number as input and return the grator of those two

// public class practice4 {

//     public static void greator(int a,int b){
//        if(a>b){
//         System.out.print(a+" is greator");
//        }
//        else if(a<b){
//         System.out.print(b+" is greator");
//        }
//        else{
//         System.out.print(a+" and "+b+" both numbers are equal");
//        }
//     }
//     public static void main(String[] args) {
//         Scanner scan= new Scanner(System.in);
//         System.out.print("enter the value of a:");
//         int a=scan.nextInt();
//         System.out.print("enter the value of b:");
//         int b=scan.nextInt();
        
//         greator(a, b);

//     }
// }


//4.write a function that takes radius as input and returns the circumference of a circle

// public class practice4 {
//    public static double circumference(int n){
//        double res = 2*Math.PI*n;
//        return res;
//    }
//     public static void main(String[] args) {
//         Scanner scan = new Scanner(System.in);
//         System.out.print("enter the radius");
//         int n = scan.nextInt();
//         double result = circumference(n);
//         System.out.print("the circumference of radius is:"+result);
//     }
// }


//5.write a function for voting eligble

// public class practice4 {
// public static void voting(int age){
//      if(age>=18){
//         System.out.print("You Are Eligible For Voting");
//      }
//      else if(age<18){
//         System.out.print(" SORRY ! You Are Not Eligible For Voting");
//      }
//      else{
//         System.out.print("Invalid Age");
//      }
// }
//     public static void main(String[] args) {
//         Scanner scan = new Scanner(System.in);
//         System.out.print("enter your age:");
//         int age = scan.nextInt();
//         voting(age);
//     }
    
// }

//6.write an infinite loop using do-while loop condition
// public class practice4 {

//     public static void main(String args[]){
//         do{
//             System.out.println("hello dunia");
//         }while(true);
//     }
// }

//7.write a program to enter the numbers till the user wants and at the end it should display the count of positive ,negative and zeros entered
// public class practice4 {

//     public static void main(String[] args) {
//         Scanner scan = new Scanner(System.in);
//         int positive =0;
//         int negative=0;
//         int zero = 0;
//         char choice;
//         do{
//             System.out.print("enter a number");
//             int num=scan.nextInt();
//             if(num>0){
//                 positive++;
//             }
//             else if(num<0){
//                 negative++;
//             }
//             else{
//                 zero++;
//             }
//             System.out.println("Do You Want To Enter Another Number:");
//             choice = scan.next().charAt(0);
//         }while(choice=='Y' || choice=='y');
//             System.out.println("you entered postive number " + positive + " times");
//             System.out.println("you entered negative number " + negative + " times");
//             System.out.println("you entered zero number " + zero + " times");
//     }
// }

//8. two numbers are entered by the user x and n.write a function to find the value of one number raised to the power of another;
// public class practice4 {

//     public static void main(String args[]){
//         Scanner scan = new Scanner(System.in);
//         System.out.print("enter the number:");
//         int x = scan.nextInt();
//         System.out.print("enter the power of number:");
//         int n = scan.nextInt();
//         int result = 1;
//         for(int i=1;i<=n;i++){
//             result = result*x;
//         }
//         System.out.println("the result is:"+result);
//     }
// }

//9.write a function that calculates the greatest common divisor of two numbers.

// public class practice4 {
//     public static int common(int a,int b){
//            while(b!=0){
//             int temp = b;
//             b = a%b;
//             a=temp;
//            }
//            return a;
           
//     }

//     public static void main(String args[]){
//         Scanner scan = new Scanner(System.in);
//         System.out.print("enter the first number:");
//         int a = scan.nextInt();
//         System.out.print("enter second number:");
//         int b = scan.nextInt();

//         int result = common(a, b);
//         System.out.println("the greatest common divisor of " +a+ " and "+b+" is:"+result);

//     }
// }


//10.write a programme to print the fibbonacci series of n terms where n is input by the user:

public class practice4 {

    public static int fibbonacci(int n){
       if(n==0){
        return 0;
       }
       if(n==1){
        return 1;
       }
       return fibbonacci(n-1)+fibbonacci(n-2);
    }
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("enter the number to print the fibbonacci series:");
        int n = scan.nextInt();
            System.out.print("the fibbonacci series up to " +n+" is:");
        for(int i=0;i<n;i++){
            System.out.print(fibbonacci(i)+" ");
        }
    }
}

