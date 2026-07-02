import java.util.*;

class AgeInvalidException extends Exception{
    public AgeInvalidException(String msg){
        super(msg);
    }
}
class customexp {
    static void checkage(int age) throws AgeInvalidException{
        if(age < 18){
            throw new AgeInvalidException("age less than 18");
        }
        else{
            System.out.println("u can vote");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();

        try{
            checkage(x);
        }
        catch(AgeInvalidException e){
            System.out.println("exp: " + e.getMessage());
        }
        sc.close();
    }
}