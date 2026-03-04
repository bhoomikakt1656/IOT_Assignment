class Animal {
    void show() {
        System.out.println("Animal is dog");
    }
}
class Dog extends Animal {
    void display() {
        System.out.println("Dog is barking");
    }
}
public class SingleInheritance {
    public static void main(String[] args) {
        Dog d = new Dog();
        d.show();
        d.display();
    }
}