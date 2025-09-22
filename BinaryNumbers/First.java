package BinaryNumbers;
//getBit method in the Bit Manipulation 
public class First {
    public static void main(String[] args) {
        int num=5;
        int pos = 2;
        int bitmask = 1<<pos;
        if((num & bitmask)==0){
            System.out.println("bit mask was 0");
        }
        else{
            System.out.println("bitmask was 1");
        }
        
    }
}
