abstract class Appliance{
    String name;
    Appliance(String name){
        this.name = name;
    }
    public void turnOn(){
        System.out.println("device is On");
    }
    abstract void operation();
}
class WashingMachine extends Appliance{
    WashingMachine(String name) {
        super(name);
    }
    public void operation(){
        System.out.println("the washing machine is running");
    }
}
class Main{
    public static void main(String[] args) {
        WashingMachine wm = new WashingMachine("washermachine");
        wm.turnOn();
        wm.operation();
    }
}