package ClassandObject;

class Employee {

    int empId;
    String empName;
    String designation;
    double salary;

    void display() {
        System.out.println("ID: " + empId);
        System.out.println("Name: " + empName);
        System.out.println("Designation: " + designation);
        System.out.println("Salary: " + salary);
        System.out.println();
    }

    public static void main(String[] args) {

        Employee e1 = new Employee();
        Employee e2 = new Employee();
        Employee e3 = new Employee();

        e1.empId = 1;
        e1.empName = "Prasanna";
        e1.designation = "Developer";
        e1.salary = 50000;

        e2.empId = 2;
        e2.empName = "Arun";
        e2.designation = "Tester";
        e2.salary = 35000;

        e3.empId = 3;
        e3.empName = "Ram";
        e3.designation = "Manager";
        e3.salary = 70000;

        e1.display();
        e2.display();
        e3.display();
    }
}
