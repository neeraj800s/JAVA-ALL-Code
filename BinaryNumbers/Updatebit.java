package BinaryNumbers;

import java.util.Scanner;

public class Updatebit {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("enter the operation only in 0 and 1:");
        //if operation 1 then update bit to one and else update bit to zero
        int operation = scan.nextInt();
        int n=5;
        int pos = 1;
        int bitmask = 1<<pos;
        
        
        //set operation
        if(operation==1){
        int newNumber = bitmask | n;
        System.out.println(newNumber);
        }
        else{
             //clear operation
             int newbitmask = ~(bitmask);
             int newNumber = newbitmask & n;
             System.out.println(newNumber);
        }
    }
}
