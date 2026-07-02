import java.util.*;
public class j10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a string");
        StringBuffer str = new StringBuffer(sc.nextLine());
        System.out.println(str);
        System.out.println(str.reverse());
        str = str.setCharAt(1, 'o');
        System.out.println(str);
        System.out.println(str.append("vro"));
        str.setLength(20);
        sc.close();
    }
}
