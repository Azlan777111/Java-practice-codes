public class const1 {
    String studentname;
    int age;
    const1(String name, int ages){
        studentname = name;
        age = ages;
    }
    void display(){
        System.out.println(studentname + " " + age);
    }
    public static void main(String args[]){
        const1 obj = new const1("azlan", 19);
        obj.display();
    }
}
 