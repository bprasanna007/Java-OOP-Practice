package Encaspulation;

class StudentMarkValidation {

    private String name;
    private int mark;

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setMark(int mark) {

        if (mark >= 0 && mark <= 100) {
            this.mark = mark;
        } else {
            System.out.println("Invalid Mark");
        }
    }

    public int getMark() {
        return mark;
    }

    public void isPass() {

        if (mark >= 50) {
            System.out.println("Pass");
        } else {
            System.out.println("Fail");
        }
    }

    public static void main(String[] args) {

        StudentMarkValidation s1 = new StudentMarkValidation();

        s1.setName("Prasanna");
        s1.setMark(95);

        System.out.println(s1.getName());
        System.out.println(s1.getMark());
        s1.isPass();
    }
}
