class vehicle {
    int maxspeed = 260;
}
class car extends vehicle{
    int maxspeed = 300;
    void display(){
        System.out.println("max speed = "+ super.maxspeed);
    }
}
class vehiclein{
    public static void main(String[] args) {
        car small = new car();
        small.display();
    }
}