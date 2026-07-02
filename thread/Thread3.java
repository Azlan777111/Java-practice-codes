class A implements Runnable{
    public synchronized void run(){
        for(int i = 1; i <= 3; i++){
            System.out.println("Thread A: " + i);
        }
    }
}
class B implements Runnable{
    public synchronized void run(){
        for(int i = 1; i <= 3; i++){
            System.out.println("Thread B: " + i);
        }
    }
}

public class Thread3 {
    public static void main(String[] args) {
        Thread ta = new Thread(new A());
        ta.start();
        try{
            ta.sleep(2000);
        }
        catch(InterruptedException e){
            System.out.println(e.getMessage());
        }

        Thread tb = new Thread(new B());
        tb.start();
    }
}
