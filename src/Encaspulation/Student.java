package Encaspulation;


    class Student {

        private String name;
        private int id;

        public void setData(String name, int id) {
            this.name = name;
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public int getId() {
            return id;
        }

        public static void main(String[] args) {

            Student s = new Student();

            s.setData("Arun", 1);

            System.out.println("Name : " + s.getName());
            System.out.println("ID : " + s.getId());
        }
    }

