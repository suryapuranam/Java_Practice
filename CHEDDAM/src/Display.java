public class Display {

    void display(int num){
        System.out.println(5);
    }
    void display(String name){
        System.out.println("SURYA");
    }
    void display(char ch){
        System.out.println('A');
    }

    public static void main(String[] args){

        Display obj = new Display();

        obj.display(5);
        obj.display("SURYA");
        obj.display('A');
    }
}
