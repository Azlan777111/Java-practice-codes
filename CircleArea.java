import java.util.*;
class Circlefunc{
    int r;
    void getdata(){
        Scanner sc = new Scanner(System.in);
        r = sc.nextInt();
        sc.close();
    }
    double calc(){
        return 3.14*r*r;
    }
}

public class CircleArea {
   public static void main(String[] args) {
        Circlefunc cf = new Circlefunc();
        cf.getdata();
        double a = cf.calc();
        System.out.println(a);
   } 
}
