public class Thread1 extends Thread{
    public void run(){
        System.out.println(Thread.currentThread().getName() + " is running");
    }

    public static void main(String[] args) {
        Thread1 t = new Thread1();
        t.setName("Thead-A");
        t.start();
    }
}
