package Encaspulation;

class Employee {

    private String empName;
    private double salary;

    public void setName(String empName) {
        this.empName = empName;
    }

    public String getEmpName() {
        return empName;
    }

    public void setSalary(double salary) {

        if (salary >= 0) {
            this.salary = salary;
        } else {
            System.out.println("Invalid Salary");
        }
    }

    public double getSalary() {
        return salary;
    }

    public static void main(String[] args) {

        Employee emp = new Employee();

        emp.setName("jj");
        emp.setSalary(-1000);

        System.out.println(emp.getEmpName());
        System.out.println(emp.getSalary());
    }
}