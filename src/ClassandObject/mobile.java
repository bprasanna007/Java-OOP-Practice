package ClassandObject;
class Mobile {

    String brand;
    String model;
    int price;

    void display() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Price: " + price);
        System.out.println();
    }

    public static void main(String[] args) {

        Mobile m1 = new Mobile();
        Mobile m2 = new Mobile();
        Mobile m3 = new Mobile();

        m1.brand = "Samsung";
        m1.model = "S24";
        m1.price = 100000;

        m2.brand = "Apple";
        m2.model = "iPhone 15";
        m2.price = 80000;

        m3.brand = "OnePlus";
        m3.model = "13R";
        m3.price = 45000;

        m1.display();
        m2.display();
        m3.display();
    }
}
