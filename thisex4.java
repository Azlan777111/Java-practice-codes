public class thisex4 {
    void ref(){
        this.display();
        System.out.println("inside ref");
    }
    void display(){
        System.out.println("inside display");
    }
    public static void main(String[] args) {
        thisex4 ob = new thisex4();
        ob.ref();
    }
}
