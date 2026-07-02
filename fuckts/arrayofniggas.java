import java.util.*;
public class arrayofniggas {
    String name, designation;
    int id;
    double salary;


    public void getEmployee(){

        Scanner sc = new Scanner(System.in);
        System.out.println("enter name");
        name = sc.nextLine();
        System.out.println("enter designation");
        designation = sc.nextLine();
        System.out.println("enter id");
        id = sc.nextInt();
        System.out.println("enter salary");
        salary = sc.nextDouble();

    }

    public void showEmployee(){
        System.out.println("name: " + name + " designation: " + designation + " id: " + id + " salary: " + salary);
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        arrayofniggas arr[] = new arrayofniggas[3];
        for(int i = 0; i < 3; i++){
            arr[i] = new arrayofniggas();
            arr[i].getEmployee();
        }

        for(int i = 0; i < 3; i++){
            for(int j = 0; j < 3 - i - 1; j++){
                if(arr[j].name.compareToIgnoreCase(arr[j+1].name) >= 0){
                    arrayofniggas temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }

        for(int i = 0; i < 3; i++){
            arr[i].showEmployee();
        }
    }
}
