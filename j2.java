import java.util.*;
public class j2 {
    public static void main(String[] args) {
        Vector<String> v = new Vector<>();
        for(String i : args){
            v.add(i);
        }
        System.out.println(v);
    }
    
}
