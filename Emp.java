class Person{
    String name;
    int age;

    Person(String name, int age){
        this.name = name;
        this.age = age;
    }

    public void displayDetails(){
        System.out.println("name = " + name + " age = " + age);
    }
}
class Emp extends Person{
    String epid, dep;
    
    Emp(String name, int age, String epid, String dep){
        super(name, age);
        this.epid = epid;
        this.dep = dep;
    }

    void empdetails(){
        displayDetails();
        System.out.println(epid);
        System.out.println(dep);
    }
    public static void main(String[] args) {
        Emp ob = new Emp("azlan", 19, "cro", "aiml");
        ob.empdetails();
    }
}
