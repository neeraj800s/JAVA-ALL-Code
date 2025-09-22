package TWODArrays;
import java.util.*;
public class First{
    public static void main(String args[]){
        Scanner scan = new Scanner(System.in);
        System.out.println("enter the number of rows:");
        int rows = scan.nextInt();
        System.out.println("enter the columns number:");
        int cols = scan.nextInt();
        
        int numbers[][] = new int [rows][cols];

        //for input
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                numbers[i][j] = scan.nextInt();
            }
        }

        //for output
        System.out.println("your matrix is:");
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                System.out.print(numbers[i][j]+" ");
            }
            System.out.println();
        }

    }
}
