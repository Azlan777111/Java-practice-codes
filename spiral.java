import java.util.*;
public class spiral {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m,n;
        System.out.println("enter rows and columns");
        m = sc.nextInt();
        n = sc.nextInt();
        int arr[][] = new int[m][n];
        System.out.println("enter elements");
        for(int i = 0; i < m ; i++){
            for(int j = 0; j < n; j++){
                arr[i][j] = sc.nextInt();
            }
            System.out.println("");
        }
        int top = 0, right = n - 1, bottom = m-1, left = 0;
        while(top <= bottom && left <= right)
        {
            //left to right
            for(int i = left; i <= right; i++){
                System.out.println(arr[top][i]+ " ");
            }
            top++;
            //top to bottom
            for(int i = top; i <= bottom; i++){
                System.out.println(arr[i][right]+ " ");
            }
            right--;
            //right to left
            if(top <= bottom){
                for(int i = right; i >= left; i--){
                System.out.println(arr[bottom][i]+ " ");
                }
                bottom--;
            }
            if(left <= right){
                for(int i = bottom; i >= top; i--){
                System.out.println(arr[i][left]+ " ");
                }
                left++;
            }
            
        }
        sc.close();
    }
}

