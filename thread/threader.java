public class threader extends Thread{
    public void run(){
        for(int i = 1; i <= 10; i++){
            System.out.println("table of 6: " + 6*i);
        }
    }
    public static void main(String[] args) {
        threader t = new threader();
        t.start();
    }
}
