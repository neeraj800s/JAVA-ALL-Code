package Strings;
import java.util.*;

public class First {
    public static void main(String[] args) {
        // Scanner scan  = new Scanner(System.in);
        // System.out.print("enter your name:");
        // String name = scan.nextLine();
        // System.out.println("your name is: "+name);

        //1.concatination
        // String firstname = "neeraj";
        // String midddlename = "singh";
        // String lastname = "shekhawat";

        // String fullname = firstname + " " +midddlename + " " +lastname;
        // System.out.println(fullname);


        //                     2.length                   //

        // String name = "neeraj singh shekhawat";
        // System.out.print(name.length());


        //                     3.CharAt                 //

        // String name = "neeraj singh shekhawat";
        //  char ch = name.charAt(2);
        //  System.out.print(ch);
        // for(int i=0;i<name.length();i++){
        //     System.out.println(name.charAt(i));
        // }


        //                      4.Compare                   //

        // String name = "neeraj";
        // String name2 = "neeraj";


        //1.string1 > string2 = +ve value data h
        //2.string1 < string2 = -ve value data h
        //3.string1 == string2 = 0 data h

        // if(name.compareTo(name2)==0){
        //     System.out.print("strings are equal");
        // }
        // else{
        //     System.out.println("strings are not equal");
        // }

      //                         5.substring                 //substring(beg index , end index)
      // Strings are immutable

        String sentence = "my name is neeraj singh shekhawat";
        String name = sentence.substring(11,18) + sentence.substring(19, 23);
        System.out.println(name);

        

     }
}
