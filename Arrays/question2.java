package Arrays;
import java.util.Scanner;

public class question2 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("enter the size of array:");
        int size = scan.nextInt();

        int numbers [] = new int [size];  

        //for number printing
        System.out.print("enter "+size+ " elements:");
        for(int i=0;i<size;i++){
            numbers[i] = scan.nextInt();
        }

        //for searching
        System.out.println("enter the element you want to search:");
        int x = scan.nextInt();


        //for output
        for(int i = 0;i<numbers.length;i++){
            if(x==numbers[i]){
                System.out.print("the element is found at the index: "+i);
            }
        }
    }
}

