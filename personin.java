class person{
    person(){
        System.out.println("person class constructor");
    }
}
class student extends person{
    student(){
        super();
        System.out.println("Student class constructor");
    }
}
class personin {
    public static void main(String args[]){
        student s = new student();
    }
}
