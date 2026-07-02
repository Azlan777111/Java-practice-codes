class A extends Thread{
    public synchronized void run(){
        for(int i = 1; i <= 5; i++){
            System.out.println("Thread A = " + i);
        }
    }
}
class B implements Runnable{
    public synchronized void run(){
        for(int i = 1; i <= 5; i++){
            System.out.println("Thread B = " + i);
        }
    }
}
public class quest {
    public static void main(String[] args) {
        Thread ta = new A();
        Thread tb = new Thread(new B());

        ta.start();

        try{
            ta.join();
        } catch (InterruptedException e){
            System.out.println(e.getMessage());
        }

        tb.start();
    }
}
