package Arrays;
public class question{
    public static void main(String[] args) {
        // Scanner scan = new Scanner(System.in);
        int [] numbers = new int[5];
        numbers[0] = 12;
        numbers[1] = 23;
        numbers[2] = 34;
        numbers[3] = 78;
        numbers[4] = 65;

        for(int i=0;i<5;i++){
            System.out.println(numbers[i]);
        }

        //for x
        int x = 34;
        for(int i=0;i<numbers.length;i++){
            if(x==numbers[i]){
                System.out.println("the x is found at index: "+i);
            }
        }

    }
}