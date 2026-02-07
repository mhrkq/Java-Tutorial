// #61 ABSTRACT KEYWORD

class abstract_keyword 
{
    public static void main(String[] args) 
    {
        // Car obj = new Car(); // cannot create object of abstract class
        Car obj = new WagonR();
        obj.drive();
        obj.playMusic();

        Car obj1 = new updatedFerrari();
        obj1.drive();
        obj1.playMusic();
    }
}

abstract class Car // only abstract class can have abstract methods
{
    public abstract void drive(); // abstract: any subclass that extends from this class must have this method
    public abstract void fly();

    public void playMusic()
    {
        System.out.println("music playing...");
    }
}

class WagonR extends Car
{
    public void fly()
    {
        System.out.println("wheeeeee");
    }
    
    public void drive()
    {
        System.out.println("vroom vroom");
    }
}

abstract class Ferrari extends Car // if a subclass does not have all abstract methods of the parent class, it itself is also an abstract class **
{
    public void drive()
    {
        System.out.println("vroom vroom");
    }
}

// but now you cannot create an object of this abstract subclass
// to fix this, create another class that extends the abstract subclass

class updatedFerrari extends Ferrari // but this class must have the missing abstract classes **
{
    public void fly()
    {
        System.out.println("wheeeeee");
    }
}