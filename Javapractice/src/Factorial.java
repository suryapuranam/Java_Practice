public class Factorial {
    public static void main(String[]args){
       /*int i;
        int n = 5;
        int fact = 1;
        for(i = 1; i<=n;i++){

           fact =  fact * i;


        }
        System.out.println(fact);*/

       /* int i =1;
        int n=5;
        int fact=1;
        while(i <= n)
        {
            fact = fact * i;
            i++;
        }
        System.out.println(fact);*/
        int i = 1;
        int n = 5;
        int fact = 1;
        do{
            fact = fact * i;
              i++;
              //System.out.println(fact);//

        }while(i<=n);
        System.out.println(fact);


    }
}
