public class thisex3 {
    int a, b;
    thisex3(){
        this.a = a;
        this.b = b;
    }
    thisex3 get(){
        return this;
    }
    void display(){
        System.out.println("a, b = " + a + ", " + b);
    }
    public static void main(String args[]){
        thisex3 ob = new thisex3();
        ob.get().display();
    }
}
