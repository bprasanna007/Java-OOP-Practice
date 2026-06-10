package inheritance;

class Person {

    int age = 25;
    String name = "Prasanna";

    void displayPerson() {
        System.out.println("Displaying Person Details");
    }
}

class Employee extends Person {

    int empId = 101;

    void displayEmployee() {
        System.out.println("Displaying Employee Details");
    }
}

class Developer extends Employee {

    String tech = "Java";

    void displayDeveloper() {
        System.out.println("Displaying Developer Details");
    }
}

public class PersonEmployeeDeveloper {

    public static void main(String[] args) {

        Developer d = new Developer();

        d.displayPerson();
        d.displayEmployee();
        d.displayDeveloper();

        System.out.println("Name : " + d.name);
        System.out.println("Age : " + d.age);
        System.out.println("Employee ID : " + d.empId);
        System.out.println("Technology : " + d.tech);
    }
}