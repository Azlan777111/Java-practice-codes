import java.util.*;

interface Shape{
    void input();
    void process();
    void output();
}

class ellipse implements Shape{
    double area, a, b;
    public void input(){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a and b");
        a = sc.nextDouble();
        b = sc.nextDouble();
    }
    public void process(){
        area = a*b;
    }
    public void output(){
        System.out.println("area = " + area);
    }
}

class Main1{
    public static void main(String[] args) {
        ellipse e = new ellipse();

        e.input();
        e.process();
        e.output();
    }
}