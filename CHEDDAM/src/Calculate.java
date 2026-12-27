public class Calculate {

    public int addition(){

        int a= 10;
        int b = 20;
        int result = a+b;
        return result;
    }

    public static void main(String[]args) {

        Calculate obj = new Calculate();
        int result = obj.addition();
        System.out.println(result);
    }
}
