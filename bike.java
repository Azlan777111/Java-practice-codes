class bike{
    int a,b;
    bike(){
        this(10,20);
        System.out.println("inside default constructor");
    }
    bike(int a, int b){
        this.a = a;
        this.b = b;
        System.out.println("inside para const");
    }
    bike (bike obj){
        this.a = obj.a;
        this.b = obj.b;
        System.out.println("inside copy const");
    }
    void disp(){
        System.out.println("a = " + a);
    }
    public static void main(String[] args) {
        bike ob = new bike();
        bike copy_ob = new bike(ob);
        ob.disp();
        copy_ob.disp();

    }
}