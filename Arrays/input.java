package Arrays;
import java.util.*;

public class input {
    public static void main(String args[]){
        Scanner scan = new Scanner(System.in);
        System.out.print("enter the size of array:");
        int size = scan.nextInt();
        int [] numbers = new int[size];

        //for input
        System.out.println("enter the "+size+" elements:");
        for(int i=0;i<size;i++){
            numbers[i] = scan.nextInt();
        }

        //for output
        for(int i=0;i<size;i++){
            System.out.println("you entered "+numbers[i]);
        }
    }
}
