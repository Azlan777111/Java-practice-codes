abstract class Shape{
    abstract void calculateArea();
    abstract void calculatePeri();
}
class circle extends Shape{
    int r = 10;
    public void calculateArea(){
        System.out.println("area = " + Math.PI*r*r);
    }
    public void calculatePeri(){
        System.out.println("peri = " + Math.PI*r*2);
    }
}
class Rectangle extends Shape{
    int a = 10, b = 20;
    public void calculateArea(){
        System.out.println("area = " + a*b);
    }
    public void calculatePeri(){
        System.out.println("peri = " + 2*(a+b));
    }
}
public class Mainabs {
    public static void main(String[] args) {
        Shape ob;

        ob = new circle();
        ob.calculateArea();
        ob.calculatePeri();
        
        ob = new Rectangle();
        ob.calculateArea();
        ob.calculatePeri();
    }
}
