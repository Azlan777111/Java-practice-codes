import java.util.*;

public class crosser {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a number");
        int n = sc.nextInt();
        int rows = 30;
        int[][] arr = new int[rows][rows];

        int num = 1;

        for (int i = 0; i < rows; i++) {

            if (i % 2 == 0) { 
                for (int j = i; j >= 0 && num <= n; j--) {
                    arr[i][j] = num++;
                }
            } else {
                for (int j = 0; j <= i && num <= n; j++) {
                    arr[i][j] = num++;
                }
            }
        }
        for(int i = 0; i < rows; i++){
            for(int j = 0; j < rows; j++){
                if (arr[i][j] != 0){
                    System.out.print(arr[i][j] + " ");
                }
            }
            System.out.println("");
        }

        for (int j = 0; j < rows; j++) {
            for (int i = 0; i < rows; i++) {

                if (arr[i][j] != 0)
                    System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}
