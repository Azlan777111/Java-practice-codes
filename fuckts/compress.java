import java.util.*;
public class compress {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter uncompressed");
        String uncomp = sc.nextLine().trim().toLowerCase();
        char arr[] = uncomp.toCharArray();
        String comp = "";
        int u = 1;
        for(int i = 1; i < arr.length; i++){
            if(arr[i] == arr[i-1]){
                u++;
            }
            else{
                comp += arr[i-1];
                comp += u;
                u = 1;
            }
        }
        comp += arr[arr.length - 1];
        comp += u;

        
        System.out.println(comp);
    }
}
