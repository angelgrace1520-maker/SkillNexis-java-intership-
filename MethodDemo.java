class Addition {
    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }
}

class Animal {
    void sound() {
        System.out.println("Animal makes sound");
    }
}

class Dog extends Animal {
    void sound() {
        System.out.println("Dog barks");
    }
}

public class MethodDemo {
    public static void main(String[] args) {

        Addition a = new Addition();

        System.out.println("Overloading: " + a.add(10, 20));
        System.out.println("Overloading: " + a.add(10, 20, 30));

        Dog d = new Dog();
        d.sound();
    }
}