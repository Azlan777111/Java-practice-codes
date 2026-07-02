import java.util.*;
class MarksOutOfBoundsException extends Exception{
    public MarksOutOfBoundsException(String msg){
        super(msg);
    }
}
class textmarks{
    static void checkMarks(int marks) throws MarksOutOfBoundsException{
        if(marks > 100 || marks < 0){
            throw new MarksOutOfBoundsException("marks should lie in the range [0, 100]");
        }
        else{
            System.out.println("marks: " + marks);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try{
            System.out.println("Enter your marks: ");
            int m = sc.nextInt();
            checkMarks(m);
        } catch (MarksOutOfBoundsException e) {
            System.out.println("exception: " + e.getMessage());
        }
    }
}