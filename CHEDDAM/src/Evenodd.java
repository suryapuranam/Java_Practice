import java.util.Scanner;

public class Evenodd{

     void Checkevenorodd(int n){

        if(n%2==0){
            System.out.println("THE NUMBER IS EVEN");
        }
        else{
            System.out.println("THE NUMBER IS ODD");

        }
    }

    public static void main(String[] args){

        Scanner Sc = new Scanner(System.in);

        System.out.println("please enter a number");

        int n =Sc.nextInt();


        Evenodd obj = new Evenodd();

        obj.Checkevenorodd(n);

        Sc.close();




    }

}


