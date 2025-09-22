package QUESTIONS;
import java.util.*;
public class practice2 {
   public static void main(String[] args) {
    //get a number from user and chack whether a number is positive or negative

    // Scanner scan = new Scanner(System.in);
    // System.out.println("enter a number:");
    // int num = scan.nextInt();
    // if(num>0){
    //     System.out.println("number is positive");
    // }
    // else if(num<0){
    //     System.out.println("number is negative");
    // }
    // else{
    //     System.out.println("number is equal to zero");
    // }



//get a number from user as an input and check whether the given number is even or odd
//   Scanner scan = new Scanner(System.in);
//   System.out.println("enter a number:");
//   int num = scan.nextInt();
//   if(num%2==0){
//     System.out.println("number is even");
//   }
//   else if(num%2!=0){
//     System.out.println("number is odd");
//   }
//   else{
//     System.out.println("enter a valid number");
//   }



//write a programme that takes marks of different subjects and show students grade after calculation


Scanner scan  = new Scanner(System.in);
System.out.println("enter your marks");
System.out.println("English:");
int eng = scan.nextInt();
System.out.println("Hindi");
int hin = scan.nextInt();
System.out.println("Computer");
int comp = scan.nextInt();
int total = eng+hin+comp;
if(total>=90 && total<100){
     System.out.println("your grade is A");
}
else if(total>=80 && total<90){
    System.out.println("your grade is B");
}
else{
    System.out.println("you are failed");
}


   } 


}
