
import java.util.*;
public class fv1 {
    final double pi;
    fv1(double pi){
        this.pi = pi;
        System.out.print(pi);
    }
    static double getData(){
        Scanner sc = new Scanner(System.in);
        double pi = sc.nextDouble();
        return pi;
    }
    public static void main(String[] args) {
        double x = fv1.getData();
        fv1 ob = new fv1(x);
    }
}
