public class Square {

    public int square(int n){



        int result = (n)*(n)*(n);

        System.out.println(result);
        return result;
    }

    public static void main(String[] args){

        Square obj = new Square();
        int result = obj.square(3);
        System.out.println(result);
    }
}
