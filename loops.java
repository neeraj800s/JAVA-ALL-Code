import java.util.*;
public class loops {
    public static void main(String[] args){
        // int i=1;
        // while(i<=10){
        //     System.out.println("hello Neeraj");
        //     i++;
        // }
        Scanner scan = new Scanner(System.in);
        System.out.println("enter a number:");
        int value = scan.nextInt();
        int i = 1;
        while(i<=10){
            System.out.println(value+ " * " +i+ " = "+value*i);
            i++;
        }
    }
}
