public class newpac {
    int a;
    int b;
    
    newpac(){
        a = 10;
        b = 302;
    }
    newpac returnobj(){
        return this;
    }
    void display(){
        System.out.println("a = " + a + " b = " + b);
    }
    public static void main(String[] args) {
        newpac ob = new newpac();
        ob.returnobj().display();
    }
}
