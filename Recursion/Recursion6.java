package Recursion;
//print x ki power n(stack-high = n);
public class Recursion6 {

    public static int calculatePower(int x , int n){
        if(n==0) return 1;
        if(x==0) return 0;
        int Xpowernm1 =  calculatePower(x, n-1);
        int xpower = x*Xpowernm1;
        return xpower;
    }
    public static void main(String[] args) {
        int x=2;
        int n=5;
        int ans = calculatePower(x, n);
        System.out.println(ans);
    }
}
