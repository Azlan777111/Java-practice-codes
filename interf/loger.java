abstract class bike{
    abstract void run();

    void start(){
        System.out.println("the bike is start");
    }
}
public class loger extends bike {
    void run(){
        System.out.println("bike is run");
    }
    public static void main(String[] args) {
        bike ob = new loger();
        ob.start();
        ob.run();
    }
    
}
