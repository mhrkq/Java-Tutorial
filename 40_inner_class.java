// #62 INNER CLASS

class inner_class 
{
    public static void main(String[] args) 
    {
        Az obj = new Az();
        obj.show();

        Az.Bz obj1 = obj.new Bz(); 
        // if you want to create an object of B, you need an object of A first
        // just like how non-static methods cannot be called without first instantiating an object of that class,
        // the same goes for creating an object of B, you need an object of A first, class B is "like a non-static method"
        obj1.config();

        Az.Cz obj2 = new Az.Cz();
        obj2.test();
    }
}

class Az
{
    int age;

    public void show()
    {
        System.out.println("in A show");
    }
    
    class Bz
    {
        public void config()
        {
            System.out.println("in B config");
        }
    }

    static class Cz 
    // only inner class can be static
    // it does NOT belong to an instance of the outer class, it belongs to the class itself
    // do not need an object of Az to create a Cz object
    
    // Inside a static inner class:
    // You cannot access non-static members of the outer class directly (no age or show()).
    // You can access static members of the outer class
    {
        public void test()
        {
            System.out.println("in C test");
        }
    }
}