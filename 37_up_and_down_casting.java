// #59 UPCASTING AND DOWNCASTING

class up_and_down_casting 
{
    public static void main(String[] args) 
    {
        double d = 4.5;

        int i = (int) d; // typecasting

        System.out.println(i);

        A1 obj = (A1) new B1(); // upcasting - (A1) is redundant
        // reference of type A1 points to B1 object
        // even though the reference is A1, the actual object is still B1
        obj.showA(); // obj is of class B1, but uses method in class A1
    //    obj.showB(); // have an error, as obj has been upcasted, so it cannot use method in B1 even though it is of class B1

        B1 obj1 = (B1) obj; // downcasting
    //  B1 obj1 = new B1();
        obj1.showB();
        obj1.showA();

    //  obj and obj1 are references to the same object, 
    //  but obj has been upcasted to type A1, 
    //  and obj1 has been downcasted to type B1, 
    //  so obj cannot use methods in B1 
    //  but obj1 can

    //  a reference type must be the same as or a superclass of the object type
    //  cannot “upgrade” a superclass object to a subclass reference
    //  so an object of type A1 cannot be referenced with type B1
    //  but an object of type B1 can be referenced with type A1 or B1

    //  Reference type (the type of the variable, e.g., A1 obj) → matters at compile time.
    //  The compiler only allows you to call methods that exist in the reference type

    //  Object type (the actual type of the object in the heap, e.g., new B1()) → matters at runtime.
    //  Determines which implementation of a method actually executes (important with overriding).
    }
}

class A1
{
    public void showA()
    {
        System.out.println("in A1 show");
    }
}

class B1 extends A1
{
    public void showB()
    {
        System.out.println("in B1 show");
    }
}