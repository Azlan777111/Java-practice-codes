import java.util.*;
public class j11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter length");
        int n = sc.nextInt();
        Vector<Integer> v= new Vector<>(n);
        System.out.println("enter elemnts");
        for(int i = 0; i < n; i++) v.add(sc.nextInt());
        for(int i = 0; i < n-1; i++){
            if(v.get(i+1) - v.get(i) != 1){
                System.out.println((v.get(i+1)+ v.get(i))/2);
                break;
            }
        }
        sc.close();
    }
}
