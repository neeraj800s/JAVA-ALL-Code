package Functions;

import java.util.Scanner;

public class Fibonacci{

    public static int fibbo(int n){
        if(n <= 1) return n;
        return fibbo(n-1) + fibbo(n-2);
    }
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter The Number Of N:");
        int n = scan.nextInt();

        for(int i=1;i<=n;i++){
            int var = fibbo(i);
            System.out.println(var);
        }

    }
}