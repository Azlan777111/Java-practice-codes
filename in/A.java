class c{
    public void d1(){
        System.out.println("inside c");
    }
}
class b extends c{
    public void d2(){
        System.out.println("inside b");
    }
}
class A extends b{
    public static void main(String[] args) {
        A ob = new A();
        ob.d1();
    }
}