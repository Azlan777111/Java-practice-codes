import java.util.*;
public class j5 {
   public static void main(String[] args) {
        System.out.println("enter string");
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        str = str.substring(str.indexOf('(')+1, str.indexOf(')'));
        System.out.println(str);
        sc.close();
   } 
}
