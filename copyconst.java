public class copyconst {
    int a; 
    copyconst(){
        this(10);
        System.out.println("inside default const");
    }
    copyconst(int a){
        this.a = a;
        System.out.println("inside parameterized const");
    }
    copyconst(copyconst obj){
        this.a = obj.a;
        System.out.println("inside copy const");
    }
    void display(){
        System.out.println("a = " + a);
    }
    public static void main(String[] args) {
        copyconst ob = new copyconst();
        copyconst copy_ob = new copyconst(ob);
        ob.display();
        copy_ob.display();
    }
}
