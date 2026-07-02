import java.util.*;
class Exterior{
    int x,y,z;
    public void getArea(){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter x,y,z");

        x = sc.nextInt();
        y = sc.nextInt();
        z = sc.nextInt();

    }
}
class Paint extends Exterior{
    int color;
    int company;

    public void getColor(){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter 1 for red and 2 for blue");
        if(sc.nextInt() == 1){
            color = 100;
        } else {
            color = 50;
        }
        System.out.println("enter 1 for abc and 2 for xyz");
        if(sc.nextInt() == 1){
            company = 2;
        } else {
            company = 3;
        }
    }
}
class Bill extends Paint{
    public void show(){
        System.out.println("final bill = " + (x*y*z*company*color));
    }
}
public class mainer {
    public static void main(String[] args) {
        Bill ob = new Bill();
        ob.getArea();
        ob.getColor();
        ob.show();
    }

}
