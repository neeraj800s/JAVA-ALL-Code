public class Classes {

    public static void main(String[] args) {
        Students x = new Students();
        x.rno = 1033;
        x.percent=76.33;
        x.name = "NEERAJ SINGH SHEKHAWAT";

        Students y = new Students();
        y.name = "PRIYANSHU";
        y.percent = 60.33;
        y.rno = 1034;

        System.out.println(x.name+ " "+x.percent+" " +x.rno);
        System.out.println(y.name+ " "+y.percent+" " +y.rno);



    }
}
