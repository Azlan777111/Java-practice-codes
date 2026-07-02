public class exp1 {
    public static void main(){
        try{
            int a = 100/0;
        }
        catch(ArithmeticException e){
            System.out.println("cannot divide by 0");
        }
        finally{
            System.out.println("block is finally executed");
        }
    }
}