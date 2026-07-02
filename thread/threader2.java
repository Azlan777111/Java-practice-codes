public class threader2 implements Runnable {
    public void run(){
        System.out.println("death to idf");
    }

    public static void main(String[] args) {
        Thread t = new Thread(new threader2());
        t.start();
    }
}
