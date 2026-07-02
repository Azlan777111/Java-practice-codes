import java.util.Scanner;
//5d
class questions {
    static int c = 0;
    
    static void counter(){
        c++;
    }
    static int count(){
        return c;
    }
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("how many objects do u want to create?");
        int n = sc.nextInt();
        for(int i = 1; i <= n; i++) counter();
        int objects = count();
        System.out.println("number of objects created = " + objects);
        sc.close();
    }
}