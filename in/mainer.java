class Vehicle {
    public void start(){
        System.out.println("vehicle start");
    }
}
class Car extends Vehicle {
    public void drive(){
        System.out.println("car drive");
    }
}
class ElectricCar extends Car {
    public void charge(){
        System.out.println("car charge");
    }
}
public class mainer {
    public static void main(String[] args) {
        ElectricCar ev = new ElectricCar();
        ev.start();
        ev.drive();
        ev.charge();
    }
}
