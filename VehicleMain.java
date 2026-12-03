class Vehicle {
    void display() {
        System.out.println("This is a Vehicle");
    }
}

class Car extends Vehicle {
    void display() {
        System.out.println("This is a Car");
    }
}

class Bike extends Vehicle {
    void display() {
        System.out.println("This is a Bike");
    }
}

public class VehicleMain {
    public static void main(String[] args) {
        Car c = new Car();
        Bike b = new Bike();

        c.display();
        b.display();
    }
}