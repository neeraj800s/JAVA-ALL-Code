package BinaryNumbers;
//set bit mathod in Bit Manipulation
public class setBit {
    public static void main(String[] args) {
        int num=5;
        int pos = 1;
        int bitmask = 1<<pos;

        int newnumber = bitmask | num;
        System.out.println(newnumber);

    }
}
