class person{
    String name;
    int age;

    person(String name, int age){
        this.name = name;
        this.age = age;
    }

    public void showPerson(){
        System.out.println("name: " + name + " age: "+ age);
    }
}
class emp extends person{
    String post;
    int salary;
    
    emp(String name, int age, String post, int salary){
        super(name,age);
        this.post = post;
        this.salary = salary;
    }

    public void showEmployee(){
        super.showPerson();
        System.out.println("post: " + post + " salary: " + salary);
    }
}

public class bros {
    public static void main(String[] args) {
        emp e = new emp("bros", 19, "start up founder", 99999999);
        e.showEmployee();
    }
}
