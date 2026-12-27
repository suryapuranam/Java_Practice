public class Alleven1to50 {


    public void printeven(){

        int i = 1;
        while(i<=50){
            if(i%2==0){
                System.out.print(i +" ");
            }

            i++;
        }
    }
    public static void main(String[] args){
        Alleven1to50 obj = new Alleven1to50();

        obj.printeven();


    }

}
