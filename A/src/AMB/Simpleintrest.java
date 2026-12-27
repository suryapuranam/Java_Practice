package AMB;

public class Simpleintrest {
    public static void main(String[]args) {
        //SIMPLE INTREST FORMULA =
        //SI = (P x T x R)/1OO
        int principle = 10000;
        int time = 2;//YEARS//
        int rate_of_intrest = 5;
        int simpleintrest = (principle * time * rate_of_intrest) / 100;

        System.out.println(simpleintrest);
    }

}
