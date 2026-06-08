package ClassandObject;

class employee {

    int empId;
    String empName;
    double salary;

    void display() {
        System.out.println(empId + " " + empName + " " + salary);
    }
}

public class employeeSalaryAnalysis {

    public static void main(String[] args) {

        employee e1 = new employee();
        employee e2 = new employee();
        employee e3 = new employee();
        employee e4 = new employee();
        employee e5 = new employee();

        e1.empId = 1;
        e1.empName = "A";
        e1.salary = 10000;

        e2.empId = 2;
        e2.empName = "B";
        e2.salary = 20000;

        e3.empId = 3;
        e3.empName = "C";
        e3.salary = 30000;

        e4.empId = 4;
        e4.empName = "D";
        e4.salary = 40000;

        e5.empId = 5;
        e5.empName = "E";
        e5.salary = 50000;

        e1.display();
        e2.display();
        e3.display();
        e4.display();
        e5.display();

        double highest = e1.salary;
        String highestName = e1.empName;

        if (e2.salary > highest) {
            highest = e2.salary;
            highestName = e2.empName;
        }

        if (e3.salary > highest) {
            highest = e3.salary;
            highestName = e3.empName;
        }

        if (e4.salary > highest) {
            highest = e4.salary;
            highestName = e4.empName;
        }

        if (e5.salary > highest) {
            highest = e5.salary;
            highestName = e5.empName;
        }

        System.out.println("\nHighest Salary Employee");
        System.out.println("Name: " + highestName);
        System.out.println("Salary: " + highest);

        double average =
                (e1.salary + e2.salary + e3.salary + e4.salary + e5.salary) / 5;

        System.out.println("Average Salary: " + average);
    }
}