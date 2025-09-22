import java.util.*;
public class switchs {
    public static void main(String[] args) {
        Scanner scan  = new Scanner(System.in);
        System.out.println("enter an alphabet:");
        char value = scan.next().charAt(0);
        switch (value) {
            case 'a':
            System.out.println("you entered a vowel");
            break;
            case 'b':
            System.out.println("you entered a letter");
            break;
            case 'e':
            System.out.println("you entered a vowel");
            break;
            case 'l':
            System.out.println("you entered a letter");
            break;
            case 'i':
            System.out.println("you entered a vowel");
            break;
        
            default:
            System.out.println("enetr a valid character");
                break;
        }
    }
}
