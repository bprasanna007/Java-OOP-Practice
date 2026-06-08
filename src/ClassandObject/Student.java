package ClassandObject;

class Student {

    int studentId;
    String name;
    String department;

    void display() {
        System.out.println("Student ID : " + studentId);
        System.out.println("Name       : " + name);
        System.out.println("Department : " + department);
        System.out.println();
    }

    public static void main(String[] args) {

        Student s1 = new Student();
        Student s2 = new Student();

        s1.studentId = 101;
        s1.name = "Prasanna";
        s1.department = "CSE";

        s2.studentId = 102;
        s2.name = "Arun";
        s2.department = "ECE";

        s1.display();
        s2.display();
    }
}
