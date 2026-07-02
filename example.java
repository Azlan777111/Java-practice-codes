public class example {
    int a;
    int b;
    example(int a, int b){
        this.a = a;
        this.b = b;
    }
    void display(){
        System.out.println("a = " + a);
        System.out.println("b = " + b);
    }
    public static void main(String args[]){
        example e = new example(10,20);
        e.display();
    }
}
