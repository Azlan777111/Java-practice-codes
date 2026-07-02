import java.util.*;
class banker{
    private double balance;
    banker(balance){
        this.balance = balance;
    }
    public void withdraw(double amt){
        if(balance >= amt){
            try{
                Thread.sleep(2000);
            }
            catch(InterruptedException e){
                System.out.println("expection caught: " + e.getMessage());
            }
            System.out.println(Thread.currentThread().getName() + " is withdrawing " + amt);
            balance -= amt;
            System.out.println("withdrawl successful! BALANCE = " + balance);

        }
    }
}
class UserThread extends Thread{
    banker acc;
    UserThread(banker acc, String name ,double wd){
        super(name);
        this.acc = acc;
    }
    public void run(){
        acc.withdraw(wd);
    }
}

public class bankbank {
    public static void main(String[] args) {
        System.out.println("enter ur bank balance");
        Scanner sc = new Scanner(System.in);
        bankbank account = new bankbank(sc.nextInt());
        System.out.println("enter withdrawl amount: ");
        int wd = sc.nextInt();
        UserThread t1 = new UserThread(account, "Thread-1", wd);
        UserThread t2 = new UserThread(account, "Thread-2", wd);
        t1.start();
        t2.start();
    }
}