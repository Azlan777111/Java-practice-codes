class star implements Runnable{
    public synchronized void run(){
        for(int i = 0; i < 5; i++){
            System.out.print("*");

            try{
                Thread.sleep(2000);
            } catch (Exception e){}
        }
    }
}
class slash extends Thread{
    public synchronized void run(){
        for(int i = 0; i < 5; i++){
            System.out.print("/");
    
            try{
                Thread.sleep(2000);
            } catch (Exception e){}
        }
    }  
}
public class trtr {
    public static void main(String[] args) {
        slash tslash = new slash();
        Thread tstar = new Thread(new star());

        tslash.start();
        tstar.start();
    }
}
