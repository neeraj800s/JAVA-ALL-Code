public class Passing {
    public static class Students{
       
        String name;
        int rno;
        double percentage;
        
    }
    public static void fun(Students first){
        System.out.println(first.name);
        return;
    }
    public static void change(Students first){
         first.name = "Priyanshu";
    }
    public static void main(String[] args) {
        Students first = new Students();
        first.name = "neeraj";
        first.rno = 13422;
        first.percentage = 76.33;
        System.out.println(first.name);
        change(first);
        System.out.println(first.name);

    }
}
