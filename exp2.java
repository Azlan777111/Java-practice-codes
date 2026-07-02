public class exp2 {
    public static void main(String[] args) {
        int arr[] = new int[10];
        try {
            try {
                System.out.println(arr[100]);
            } 
            catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("aioob ex");
            }
            arr[29] = 20 / 0;
        } 
        catch (ArithmeticException e) {
            System.out.println("arithmetic");
        } 
    }
}
