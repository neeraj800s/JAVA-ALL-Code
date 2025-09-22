package Functions;

public class printing {

    public static void Count(int n){
            if(n>10) return;
            
            Count(n+1);
            System.out.println(n);
        
        }
    public static void main(String[] args) {
        int n = 1;
        Count(n);
    }
}
