package TWODArrays;
import java.util.*;

public class question {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("enter the numbers of rows:");
        int rows = scan.nextInt();
        System.out.print("Enter The Numbers Of Columns:");
        int cols = scan.nextInt();


        int numbers[][] = new int[rows][cols];

        //for input
        System.out.print("Enter The "+rows+" rows and "+cols+" columns:");
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                numbers[i][j] = scan.nextInt();
            }
        }

        //for searching
        System.out.print("Enter The Element That You Want To Search:");
        int x = scan.nextInt();

        //for output
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                if(x==numbers[i][j]){
                    System.out.println("The Element Is Found At The Indics: "+i+" and "+j);
                }
                // System.out.print(numbers[i][j]);
            }
        }
    }
}
