import java.util.*;
class IsNiggerException extends Exception{
    public IsNiggerException(String msg){
        super(msg);
    }
}

public class fuckthisshit {
    static void checkExp(String race) throws IsNiggerException{
        if(race.compareToIgnoreCase("NIGGER") == 0|| race.compareToIgnoreCase("black") == 0){
            throw new IsNiggerException("NIGGA SPOTTED");
        }
        else{
            System.out.println("no niggaer in sight ");
        }
    }
    public static void main(String[] args) {
        System.out.println("enter race");
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        try{
            checkExp(str);
        } catch (Exception E){
            System.out.println(E.getMessage());
        }
    }
}
