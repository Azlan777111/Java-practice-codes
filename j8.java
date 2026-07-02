import java.util.*;
public class j8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arr[][] = new int[5][];
        for(int i = 0; i < 5; i++) arr[i] = new int[5-i];
        for(int i = 0; i < 5; i++){
            for(int j = 0; j < arr[i].length; j++){
                arr[i][j] = j+1;
            }
        }
        for(int i = 0; i < 5; i++){
            for(int j = 0; j < arr[i].length; j++){
                System.out.print(arr[i][j] + " ");
            }
            System.out.println("");
        }
        sc.close();
    }
}
