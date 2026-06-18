class Calculator {
    public int add(int a, int b) {
        return a + b;
    }

    public int add(int a, int b, int c) {
        return a + b + c;
    }
}

class Animal {
    public void sound() {
        System.out.println("Animal makes sound");
    }
}

class Dog extends Animal {
    @Override
    public void sound() {
        System.out.println("Dog barks");
    }
}

public class PolymorphismDemo {
    public static void main(String[] args) {
        Calculator calc = new Calculator();

        System.out.println("Addition of 2 numbers: " + calc.add(2, 4));
        System.out.println("Addition of 3 numbres: " + calc.add(1, 2, 5));

        System.out.println();

        Animal animal = new Dog();
        animal.sound();
    }
}
