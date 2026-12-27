 class Multiply {


     void multiply1(int a, int b) {
         System.out.println(a * b);
     }

     void multiply2(int a, int b, int c) {
         System.out.println(a * b * c);
     }


     public static void main(String[] args) {

         Multiply obj = new Multiply();
         obj.multiply1(5, 10);
         obj.multiply2(5, 10, 15);
     }
 }
