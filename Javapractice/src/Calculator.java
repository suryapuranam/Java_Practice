public class Calculator {

    public int add(int n1,int n2){
        int r = n1 + n2 ;
        return r;

    }
}
    class Demo{

public static void main(String[]args) {

    int n1 = 4;
    int n2 = 5;
    Calculator Calc = new Calculator();
    int r = Calc.add(n1,n2);
    System.out.println(r);
}

}
