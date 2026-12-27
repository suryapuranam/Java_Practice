package AMB;

public class StudentStatic {

    static String college = "AUDISANKARA";

    String name;
    public static void main (String[]args){

        StudentStatic s1 = new StudentStatic();
        StudentStatic s2 = new StudentStatic();

        s1.name = "surya";
        s2.name =  "nayab";

        System.out.println(s1.name);
        System.out.println(s2.name);

        System.out.println(StudentStatic.college);


    }

}
