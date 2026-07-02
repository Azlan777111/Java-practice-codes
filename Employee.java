import java.util.Scanner;

class Employee {
    
    int empid;
    String empname, designation;
    double salary;
    
    static Scanner sc = new Scanner(System.in);
    
    void getEmployee() {
        System.out.print("Enter Employee ID: ");
        empid = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Employee Name: ");
        empname = sc.nextLine();
        System.out.print("Enter Designation: ");
        designation = sc.nextLine();
        System.out.print("Enter Salary: ");
        salary = sc.nextDouble();
    }
    
    String showGrade() {
        if (salary >= 100000) return "A";
        else if (salary >= 70000)  return "B";
        else if (salary >= 40000)  return "C";
        else if (salary >= 20000)  return "D";
        else return "E";
    }
    
    void showEmployee() {
        System.out.println("\nEmployee Details\n");
        System.out.println("ID          : " + empid);
        System.out.println("Name        : " + empname);
        System.out.println("Designation : " + designation);
        System.out.println("Salary      : " + salary);
        System.out.println("Grade       : " + showGrade());
    }
    
    public static void main(String args[]) {
        System.out.print("How many employees? ");
        int n = sc.nextInt();
        Employee[] emp = new Employee[n];
        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Employee " + (i+1)+"\n");
            emp[i] = new Employee();
            emp[i].getEmployee();
        }
        for (int i = 0; i < n; i++) {
            emp[i].showEmployee();
        }
        sc.close();
    }
}