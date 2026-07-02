interface printable {
    void print();
}
interface showable extends printable{
    void show();
}
public class doublein implements showable {
    public void print(){
        System.out.println("printing");
    }
    public void show(){
        System.out.println("showing");
    }
    public static void main(String[] args) {
        doublein ob = new doublein();
        ob.print();
        ob.show();
    }
}
