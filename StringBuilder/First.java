package StringBuilder;

public class First {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("neeraj");
        System.out.println(sb);
        System.out.println(sb.charAt(1));

        //    set char at index    //
        // sb.setCharAt(0, 'd');
        // System.out.println(sb);

        //        insert             //
        
        // sb.insert(0, 's');
        // System.out.println(sb);

        // sb.insert(2,"d");
        // System.out.println(sb);


        //         delete          //
        
        // sb.delete(2, 3);
        // System.out.println(sb);

        StringBuilder sc = new StringBuilder("h");
        sc.append("e");
        sc.append("l");
        sc.append("l");
        sc.append("o");
        System.out.println(sc.length());
    }
}
