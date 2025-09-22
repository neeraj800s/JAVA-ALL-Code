package Recursion;
public class Recursion7 {
    

    public static void printRev(String name , int index){
        if(index==0){
            System.out.println(name.charAt(index));
            return;
        }
            
        System.out.println(name.charAt(index));
        printRev(name, index-1);
    }
    public static void main(String[] args) {
        String  name = "neeraj";
        int index = name.length()-1;
        
        printRev(name,index);
    }
}