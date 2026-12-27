public class computer {
    public void playmusic() {
        System.out.println("Play the music");

    }

    public String getmeapen(int cost) {

        if(cost>=555)
        return ("pen");
        else
            return("nothing");
        }


    public static void main(String[] args) {

        computer obj = new computer();
        obj.playmusic();
        String iam = obj.getmeapen(10);
        System.out.println(iam);


    }
}
