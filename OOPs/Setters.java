public class Setters {

    public static class  Students {
       
        String name;
        int rollno;
        private double percent;

        public void Setroll(int roll){//setters
            rollno = roll;
        }
    }
    public static void main(String[] args) {
        Students s1 = new Students();
        s1.percent = 123;
        System.out.println(s1.percent);
    }
}
