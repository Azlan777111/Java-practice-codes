class demo{
    int a, b;
    demo(){
        a = 10;
        b = 20;
        System.out.println("inside const");
    }
    public void display(){
        System.out.println("a = " + a);
        System.out.println("b = " + b);
    }
    public static void main(String args[]){
        demo d1 = new demo();
        d1.display();
    }
}