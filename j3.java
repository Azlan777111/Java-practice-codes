import java.util.*;
import java.io.*;
public class j3 {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("number of elements to be entered");
        int n = Integer.parseInt(br.readLine());
        HashMap<Integer, Integer> hm = new HashMap<>();
        System.out.println("enter the elements");
        for(int i = 0; i < n; i++){
            int key = Integer.parseInt(br.readLine());
            hm.put(key, hm.getOrDefault(hm, 0)+1);
        }
        System.out.println(hm);
    }
}
