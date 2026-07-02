class Area{
    void ar(double r){
        System.out.println("circle " + 3.14*r*r);
    }
    void ar(int s){
        System.out.println("circle " + s*s);
    }
    void ar(int rx, int ry){
        System.out.println("rectangle " + rx*ry);
    }
}

public class overloading1 {
    public static void main(String args[]){
        Area obj = new Area();
        obj.ar(3.234);
        obj.ar(2);
        obj.ar(2,3);
    }
}
