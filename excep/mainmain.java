import java.util.*;
public class mainmain {
    int id;
    String name;
    double price;

    mainmain(int id, String name, double price){
        this.id = id;
        this.name = name;
        this.price = price;
    }
    mainmain(mainmain ob){
        this.id = ob.id;
        this.name = ob.name;
        this.price = ob.price;
    }

    void display() {
        System.out.println(id + " " + name + " " + price);
    }
    public static void main(String[] args) {
        mainmain p1 = new mainmain(2, "maza", 10.00);
        mainmain p2 = new mainmain(p1);

        System.out.println("before modify");
        p1.display();
        p2.display();
        
        p1.name = "red bull";
        p1.price = 60.00;
        
        System.out.println("after modify");
        p1.display();
        p2.display();

    }
    

}
