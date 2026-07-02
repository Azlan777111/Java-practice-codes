import java.util.*;

class bankacc {
    private int balance;

    bankacc(int balance) {
        this.balance = balance;
    }

    public synchronized void withdraw(int amount) {
        if (balance >= amount) {
            System.out.println(Thread.currentThread().getName() + " is withdrawing " + amount);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.getStackTrace();
            }
            balance -= amount;
            System.out.println(Thread.currentThread().getName() + " Withdrawl complete! Balance is: " +
                    balance);
        } else {
            System.out.println(Thread.currentThread().getName() + " Insufficent balance ");
        }
    }
}

class UserThread extends Thread {
    bankacc account;

    UserThread(bankacc account, String name, int wd) {
        super(name);
        this.account = account;
    }
    public void run() {
            account.withdraw(700);
    }
    
}

public class ques {
    public static void main(String[] args) {
        System.out.println("enter ur bank balance");
        Scanner sc = new Scanner(System.in);
        bankacc account = new bankacc(sc.nextInt());
        System.out.println("enter withdrawl amount: ");
        int wd = sc.nextInt();
        UserThread t1 = new UserThread(account, "Thread-1", wd);
        UserThread t2 = new UserThread(account, "Thread-2", wd);
        t1.start();
        t2.start();
    }
}