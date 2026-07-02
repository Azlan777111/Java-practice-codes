class printer extends Thread{
    void show(int n){
        synchronized(this){
            for(int i = 0; i < n; i++){
                System.out.println("thread A: " + n*i);
            }
        }
    }
}
public class printThread {

    public void run(){
        ob.printer(5);
    }
    public void run(){
        ob.printer(7);
    }
    public static void main(String[] args) {
        printer ob = new printer();
        
        Thread t1 = new printer();
        Thread t2 = new printer();

        t1.start();
        t2.start();
    }
}
