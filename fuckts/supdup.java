class vehicle{
    int speed = 190;
    public void message(){
        System.out.println("this is vehicle");
    }
}

class car extends vehicle{
    int speed = 120;

    public void display(){
        System.out.println(super.speed);
        super.message();
    }
}
public class supdup {
    public static void main(String[] args) {
        car ob = new car();
        ob.display();
    }
}
