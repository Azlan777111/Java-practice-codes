class Employee{
    String name;
    int id;
    double salary;
    Employee(String name, int id, double salary){
        this.name = name;
        this.id = id;
        this.salary = salary;
    }
    public void disp(){
        System.out.println("name: " + name + "\nid: " + id + "\nsalary: " + salary);
    }
}
public class arrayofobjects {
    public static void main(String[] args) {
        Employee arr[] = new Employee[3];
        arr[0] = new Employee("azlan", 19, 1000000.00);
        arr[1] = new Employee("kripa", 19, 100222);
        arr[2] = new Employee("what", 19, 1000);

        arr[0].disp();
        arr[1].disp();
        arr[2].disp();
    }
}
