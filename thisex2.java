public class thisex2 {
    int a;
    int b;

    thisex2(){
        this(10,20);
        System.out.println("inside default constructor");
    }

    thisex2(int a, int b){
        this.a = a;
        this.b = b;
        System.out.println("inside parameterized constructor");
    }

    void display(){
        System.out.println("a = " + a);
        System.out.println("b = " + b);
    }
    
    public static void main(String agrs[]){
        thisex2 ob = new thisex2();
        ob.display();
    }
}

