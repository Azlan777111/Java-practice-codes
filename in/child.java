class parent{
    public void p1(){
        System.out.println("this is parent class");
    }
}
class child extends parent{
    public void c1(){
        System.out.println("this is child class");
    }
    public static void main(String args[]){
        child ob = new child();
        ob.c1();
        ob.p1();
    }
}