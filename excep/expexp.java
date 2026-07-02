public class expexp {
    public static void main(String[] args) {
        int arr[] = new int[2];
        try{
            arr[1] = 23/0;
        }
        catch(ArithmeticException e){
            System.out.println("exception caught: " + e.getMessage());
        }
        try{
            arr[2030] = 23;
        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("exception caught: " + e.getMessage());
        }
        try{
            String str = "adf";
            char ch = str.charAt(49);
        }
        catch (StringIndexOutOfBoundsException e){
            System.out.println("exception caught: " + e.getMessage());
        }
        try{
            String str = null;
            char ch = str.charAt(49);
        }
        catch (NullPointerException e){
            System.out.println("exception caught: " + e.getMessage());
        }
    }
}
