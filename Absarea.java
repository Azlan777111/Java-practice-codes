import java.util.Scanner;

abstract class Area{
    abstract void getArea();
}

class square extends Area{
    double b;
    public void getArea(){
        Scanner sc = new Scanner(System.in);
        b = sc.nextDouble();
        System.out.println("sq area = " + b*b);
    }
}
class circle extends Area{
    double r;
    public void getArea(){
        Scanner sc = new Scanner(System.in);
        r = sc.nextDouble();
        System.out.println("sq area = " + Math.PI*r*r);
    }
}
class ellipse extends Area{
    double a, b;
    public void getArea(){
        Scanner sc = new Scanner(System.in);
        a = sc.nextDouble();
        b = sc.nextDouble();
        System.out.println("sq area = " + Math.PI*a*b);
    }
}
class Absarea{
    public static void main(String args[]){
        Area ob;

        System.out.println("enter side of square");
        ob = new square();
        ob.getArea();
        
        System.out.println("enter radius");
        ob = new circle();
        ob.getArea();
        
        System.out.println("enter a and b");
        ob = new ellipse();
        ob.getArea();
    }
}