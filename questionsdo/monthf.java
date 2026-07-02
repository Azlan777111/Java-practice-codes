import java.util.*;
class MonthFormatException extends Exception{
    public MonthFormatException(String msg){
        super(msg);
    }
}

public class monthf {
    public void checkMonth(int a) throws MonthFormatException{
        Object ob = a;
        if ((a < 0 || a > 12) && (ob instanceof Integer)){
            throw new MonthFormatException("month should be in the range [1, 12]");
        }
        else{
            System.out.println("System input accepted");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter month");
        int a = sc.nextInt();
        monthf ob = new monthf();
        try{
            ob.checkMonth(a);
        }
        catch (MonthFormatException e){
            System.out.println("exception caught = " + e.getMessage());
        }
    }
}
