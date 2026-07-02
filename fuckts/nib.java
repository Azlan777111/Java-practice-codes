import java.io.FileReader;
import java.util.*;
public class nib {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int i = sc.nextInt();
        try{
            switch(i){
                case 0:
                    int a = 10/0;
                    break;
                case 1:
                    FileReader fr = new FileReader("random ahh file");
                    break;
                case 2:
                    throw new ClassNotFoundException("class is not found");
    
            }
        } catch (Exception E){
            System.out.println(E.getMessage());
        }
    }
}
