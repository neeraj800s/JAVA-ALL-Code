package QUESTIONS;

import java.util.Scanner;

public class LinearSearch {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter The Size Of Array:");
        int size = scan.nextInt();

        int arr[] = new int[size];
        // printing elements
        System.out.println("Enter The "+size+" Elements:");
        for(int i=0;i<size;i++){
            arr[i] = scan.nextInt();
        }

        //for searching
        System.out.println("Enter The Element You Want To Search:");
        int x = scan.nextInt();
        
        //for output
        for(int i=0;i<arr.length;i++){
            if(arr[i]==x){
                System.out.println("The X is Found At Index:"+i);
            }
        }

    }
}
