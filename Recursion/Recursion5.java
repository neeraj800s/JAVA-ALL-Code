package Recursion;
//     //print fibbonacci series 
//     //First Method Using Recursion
// public class Recursion5 {

//     public static int fibbonacci(int n){
//        if(n==0) return 0;
//        if(n==1) return 1;
//        return fibbonacci(n-1) + fibbonacci(n-2);
        
//     }
//     public static void main(String[] args) {
//         int n=10;
//         for(int i=0;i<n;i++){
//             System.out.println(fibbonacci(i) + " ");
//         }
//     }
// }


//Second Method

public class Recursion5 {

    public static void printFib(int a,int b,int n){
        if(n==0){
            return;
        }
        int c = a+b;
        System.out.println(c);
        printFib(b, c, n-1);
    }
    public static void main(String[] args) {
        int a=0;int b=1;
        System.out.println(a);
        System.out.println(b);
        int n=10;
        printFib(a, b, n-2);

    }
}
