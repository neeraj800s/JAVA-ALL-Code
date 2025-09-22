package Recursion;

public class Recursion4 {
//print factorail of n number using recursion
    public static int Fact(int n ){
        if(n==1 || n==0){
            return 1;
        }
        int fact_nm1 = Fact(n-1);
        int fact_n = n*fact_nm1;
        return fact_n;

        //it is a simple method but it is also a recursion method
        // if(n==0||n==1){
        //     return 1;
        // }
        
        //     return n*Fact(n-1);
    }
    public static void main(String[] args) {
        int n=5;
        int ans = Fact(n);
        System.out.println(ans);
    }
}
