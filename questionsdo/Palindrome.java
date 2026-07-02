public class Palindrome{
    public boolean Palin(String str){
        String rev = new StringBuilder(str).reverse().toString();
        return str.equalsIgnoreCase(rev);
    }
}