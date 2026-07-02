public class newprac {
    int a;
    int b;
    newprac(){
        this(10, 20);
        System.out.println("inside default const");
    }
    newprac(int a, int b){
        this.a = a;
        this.b = b;
        System.out.println("inside para const");
    }
    void display(){
        System.out.println("a = " + a + " b = " + b);
    }
    public static void main(String[] args) {
        newprac ob = new newprac();
        ob.display();
    }
}
