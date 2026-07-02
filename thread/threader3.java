class A extends Thread {
    public synchronized void run() {
        for (int i = 1; i < 5; i++) {
            System.out.println("THREAD A " + i);
        }
    }
}

class B extends Thread {
    public synchronized void run() {
        System.out.println("\n");
        for (int i = 1; i < 5; i++) {
            System.out.println("thread B " + i);
        }
    }
}

public class threader3 {
    public static void main(String[] args) {
        Thread ta = new A();
        Thread tb = new B();

        ta.start();
        try {
            ta.join();
        } 
        catch (InterruptedException e){
            e.printStackTrace();
        }
        tb.start();
    }
}
