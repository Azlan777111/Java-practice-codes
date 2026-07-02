import java.util.*;
public class j9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter string");
        String str = sc.nextLine();
        str = str.substring(str.indexOf('(')+1, str.indexOf(')'));
        System.out.println(str);
        sc.close();
    }
}
