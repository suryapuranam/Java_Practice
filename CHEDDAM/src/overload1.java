 class S1 {

    void add(int a, int b) {
        System.out.println(a + b);
    }

    void add(int a, int b, int c) {
        System.out.println(a + b + c);
    }

    void add(double a, double b) {
        System.out.println(a + b);
    }


    public static void main(String[] args) {

        S1 obj = new S1();

        obj.add(20, 30);
        obj.add(30, 40, 50);
        obj.add(25.5, 98.99);


    }
}



