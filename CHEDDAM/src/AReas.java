 class Areas {

     void m1(int s1, int s2) {
         System.out.println(s1 * s2);  // AREA X AREA//
     }

     void m2(int lenght, int breath) {
         System.out.println(lenght * breath);  // LENGHT X BREATH //
     }

     void m3(double pie, int r1, int r2) {
         System.out.println(pie * r1 * r2);  //pie x r1 x r2 //
     }


     public static void main(String[] args) {

         Areas obj = new Areas();

         obj.m1(25, 25);
         obj.m2(5,5);
         obj.m3(22/7,7,7);

     }
 }
