import java.util.*;
public class exp3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int i = sc.nextInt();
        int j;
        try{
            switch(i){
                case 0:
                    j = 100/0;
                    break;
                case 1:
                    int b[] = null;
                    j = b[0];
                    break;
                case 5:
                    System.out.println("no exception");
                    break;
            }
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
}
