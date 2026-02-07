// #65 INTERFACE

// a container that stores the signatures of the methods to be implemented in the code segment

// https://www.infoworld.com/article/2077421/when-to-use-abstract-classes-vs-interfaces-in-java.html#:~:text=Interfaces%20are%20a%20kind%20of,Abstract%20classes%20cannot%20be%20instantiated.

class Interface 
{
    public static void main(String[] args) 
    {
        Computerz lap = new Laptopz();
        Computerz desk = new Desktopz();

        Dev mark = new Dev();
        mark.devApp(lap); // either lap/desk
    }
}

class Dev
{
    // public void devApp()
    public void devApp(Computerz obj) // only calls the "code" method when it accepts the "obj" object !!
    {
        obj.codez();
    }
}

// interface supports multiple inheritance whereas a class only supports 1
// an abstract class does not have to implement every method in an interface
// a class can extend an abstract class and implement an interface at the same time
interface Computerz // since no defined methods, make everything abstract
{
    void codez();
}

// abstract class Computerz // since no defined methods, make everything abstract
// {
//     public abstract void codez();
// }

class Laptopz implements Computerz // change "extends" to "implements"
{
    public void codez() // do not have to write public since its public by default
    {
        System.out.println("code, compile, run");
    }
}

class Desktopz implements Computerz // change "extends" to "implements"
{
    public void codez()
    {
        System.out.println("code, compile, run FASTER");
    }
}

// interface

// interface Flyable {
//     void fly();
// }

// class Bird implements Flyable {
//     public void fly() { System.out.println("Bird flying"); }
// }

// class Airplane implements Flyable {
//     public void fly() { System.out.println("Airplane flying"); }
// }

// class Drone implements Flyable {
//     public void fly() { System.out.println("Drone flying"); }
// }

// Bird is not an airplane.
// Drone is not a bird.
// But all of them can fly.
// So interface = capability / can-do

// abstract class

// abstract class Animal {
//     String name;

//     Animal(String name) {
//         this.name = name;
//     }

//     void eat() {
//         System.out.println(name + " is eating");
//     }

//     abstract void sound();
// }

// class Dog extends Animal {
//     Dog(String name) { super(name); }

//     void sound() { System.out.println("Bark"); }
// }

// class Cat extends Animal {
//     Cat(String name) { super(name); }

//     void sound() { System.out.println("Meow"); }
// }

// Dog is an Animal
// Cat is an Animal
// They share:
// name field
// eat() method
// but each has different sound()
// So abstract class = identity / is-a + shared code