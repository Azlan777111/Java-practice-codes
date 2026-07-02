import java.util.Scanner;
class Countobj {
    static int count = 0;
    Countobj(){
        count++;
    }
    void display(){
        System.out.println(count + " objects created");
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("how many objects do you want to make");
        int n = sc.nextInt();
        Countobj obj = null;
        for(int i = 1; i <= n; i++){
            obj = new Countobj();
        }
        obj.display();
        sc.close();
    }
}
