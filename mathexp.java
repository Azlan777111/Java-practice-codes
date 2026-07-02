import java.util.Scanner;

class MyException extends Exception{
    public MyException(String msg){
        super(msg);
    }
}
public class mathexp {
    static void checkDeno(double num, double div) throws MyException{
        if(div == 0){
            throw new MyException("need a bigger universe to divide by 0");
        }
        else{
            System.out.println("result: " + num/div);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter numerator and denominator");
        double n = sc.nextDouble();
        double d = sc.nextDouble();
        try{
            checkDeno(n, d);
        } catch (MyException e) {
            System.out.println("exception caught: " + e.getMessage());
        }
    }
}
