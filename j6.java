import java.util.*;
public class j6 {
    public boolean palcheck(String str){
        int len = str.length();
        for(int i = 0; i < len; i++){
            if(str.charAt(i) != str.charAt(len-i-1)){
                return false;
            }
            if(str.isEmpty()) return false;
            return true;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

    }
}
