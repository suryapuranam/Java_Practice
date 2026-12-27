public class Methods {

    public int multiply(int a, int b) {
        int surya = a * b;
        return surya;

    }

}

    class dandiya{

        public static void main(String[]args){

            int a = 50;
            int b= 25;

            Methods obj = new Methods();
           int surya =obj.multiply(a,b);
           System.out.println(surya);

        }
    }

