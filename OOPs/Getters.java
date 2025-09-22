public class Getters {


    public static class Students{

        String name;
       private int Rno;
        double percent;

        public int getRno(){ //getters
        return Rno;
    }

    }

    //function to access private variable

    
    public static void main(String[] args) {
        Students sc = new Students();
        System.out.println(sc.getRno());
    }
}
