import java.util.*;
public class single {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arr[] = new int[3];
        System.out.println("enter num");
        int i = sc.nextInt();
        try{
            switch(i){
                case 1:
                    arr[1] = 0;
                    int c = 10/arr[1];
                    break;
                case 2:
                    arr[123] = 332;
                    break;
                case 3:
                    int b[] = null;
                    int j = b[0];
                    break;
                case 4:
                    Class.forName("random class");
                    break;
                default:
                    System.out.println("no exp");
            }
        }
        catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }
}
