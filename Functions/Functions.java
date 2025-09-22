package Functions;
import java.util.*;
public class Functions {
    public static void main(String args[]){
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter Your Name: ");
        String name = scan.nextLine();

        printMyName(name);
    }
    
    public static void printMyName(String name){
        System.out.println(name);
        return;
    }
}
