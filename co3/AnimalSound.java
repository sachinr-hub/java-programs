class Animal {
    void makeSound() {
        System.out.println("Some animal sound");
    }
}

class Dog extends Animal {
    void makeSound() {
        System.out.println("Woof");
    }
}

class Cat extends Animal {
    void makeSound() {
        System.out.println("Meow");
    }
}

class Cow extends Animal {
    void makeSound() {
        System.out.println("Moo");
    }
}




public class AnimalSound {
    public static void main(String[] args) {
        Animal a1 = new Dog(); // Upcasting: reference is Animal, object is Dog
        Animal a2 = new Cat();
	Animal a3 = new Cow();
        a1.makeSound(); // Output: Woof
        a2.makeSound(); // Output: Meow
	a3.makeSound();
    }
}

