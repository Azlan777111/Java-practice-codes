public class hi {

    static int retnum(int n){
        if (n == 1){
            return 1;
        }
        return n*retnum(n-1);
    }
    public static void main(String[] args) {
        int a = retnum(5);
        System.out.println(a);
    }    
}
