import java.util.*;

public class death {
    public static int summer(int n){
        if(n == 0){
            return 0;
        }

        return n%10 + summer(n/10);
    }
    public static void main(String[] args) {

        int k = summer(333999333);
        System.out.println(k);
    }
}
