public class Construct {
    double area;
    Construct(int r){
        area = 3.141*r*r;
    }
    Construct(int h, int b){
        area = h*b;
    }
    void display(){
        System.out.println("area = " + area);
    }
    public static void main(String[] args) {
        Construct obj1 = new Construct(4);
        obj1.display();
        Construct obj2 = new Construct(3, 10);
        obj2.display();
    }
}
