class A implements Runnable{
    public synchronized void run(){
        for(int i = 1; i <= 10; i++){
            System.out.println("thread A " + i);
        }
    }
}
class B implements Runnable{
    public synchronized void run(){
        for(int i = 1; i <= 10; i++){
            System.out.println("thread B " + i);
        }
    }
}
class sync{
    public static void main(String[] args) {
        A obja = new A();
        Thread ta = new Thread(obja);
        B objb = new B();
        Thread tb = new Thread(objb);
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