public class thisexp3 {
    int a, b;

    thisexp3() {
        this(10,5);
    }

    thisexp3(int a, int b) {
        this.a = a;
        this.b = b;
    }

    thisexp3 returnOb(){
        return this;
    }

    void display(){
        System.out.println("a, b = " + a + ", " + b);
    }

    public static void main(String[] args) {
        thisexp3 ob = new thisexp3();
        ob.returnOb().display();
    }
}
