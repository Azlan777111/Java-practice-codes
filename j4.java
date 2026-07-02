import java.util.*;
public class j4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter length");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("enter elements");
        int max = Integer.MIN_VALUE;
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
            if(arr[i] >= max){
                max = arr[i];
            }
        } 
        int hash[] = new int[max+1];
        for(int i = 0; i < n; i++) hash[arr[i]] += 1;
        for(int i = 0; i <= max; i++){
            if(hash[i] != 0) System.out.print((i) + " - " + hash[i]+ " \n");
        }
        sc.close();
    }
}
