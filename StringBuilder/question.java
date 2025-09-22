package StringBuilder;
//reverse a string
public class question {
    public static void main(String[] args) {
        StringBuilder sc = new StringBuilder("neeraj");
        for(int i=0;i<sc.length()/2;i++){
            int front = i;
            int back = sc.length()-1-i;
            // System.out.println(back);

            char  frontchar = sc.charAt(front);
            char backchar = sc.charAt(back);
            
            sc.setCharAt(front, backchar);
            sc.setCharAt(back, frontchar);

        }
        System.out.println(sc);

        // String str  = "neeraj";
        // char [] arr = str.toCharArray();
        // String rev = "";

        // for(int i=arr.length-1;i>=0;i--){
        //     rev +=arr[i];
        // }
        // System.out.println(rev);
        // // System.out.println(arr);



    }
}
