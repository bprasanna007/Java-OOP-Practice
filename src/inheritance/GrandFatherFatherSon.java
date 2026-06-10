package inheritance;

class GrandFather {

    void house() {
        System.out.println("GrandFather owns a House");
    }
}

class Father extends GrandFather {

    void car() {
        System.out.println("Father owns a Car");
    }
}

class Son extends Father {

    void bike() {
        System.out.println("Son owns a Bike");
    }
}

public class GrandFatherFatherSon {

    public static void main(String[] args) {

        Son s = new Son();

        s.house();
        s.car();
        s.bike();
    }
}