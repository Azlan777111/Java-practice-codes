import java.io.*;
public class j7 {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("enter order of matrix m x n");
        int m = Integer.parseInt(br.readLine());
        int n = Integer.parseInt(br.readLine());
        int arr[][] = new int[m][n];
        System.out.println("enter the elements");
        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                arr[i][j] = Integer.parseInt(br.readLine());
            }
            System.out.println();
        }
        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                System.out.print(arr[i][j]+ " ");;
            }
            System.out.println();
        }
        int tarr[][] = new int[n][m];
        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++) 
                tarr[j][i] = arr[i][j];
        }
        for(int i = 0; i < n; i++){
            int max = tarr[i][0];
            for(int j = 1; j < m; j++){
                if(max <= tarr[i][j]) max = tarr[i][j];
            }
            System.out.println("largest number in column " + (i+1) + " is " + max);
        }
        
    }
}
