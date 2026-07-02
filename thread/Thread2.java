class Thread2 implements Runnable{
    public void run(){
        System.out.println(Thread.currentThread().getName() + " is running");
    }
    public static void main(String[] args) {
        Thread t = new Thread(new Thread2());
        t.start();
    }
}