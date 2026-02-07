// #39 STATIC BLOCK

class static_block 
{
    public static void main(String[] args) throws ClassNotFoundException
    {
        Mobile obj1 = new Mobile(); // what if want to instantiate instance var on this line?
        obj1.brand = "Apple"; // instance var
        obj1.price = 1500;
        Mobile.name = "Smartphone";

        Mobile obj2 = new Mobile(); // constructor will be called 2 times, for obj1 and obj2, but static block will only be called once

        Class.forName("Mobile"); // to load a class

        obj1.show();
        obj2.show();
    }
}

class Mobile
{
    String brand; 
    int price;
    static String name;

    static // no matter how many objects are created, static block will only be called once
    {
        name = "Phone";
        System.out.println("in static block: ");
    }

    public Mobile() // constructor
    {
        brand = ""; // default
        price = 200;
        // name = "Phone"; // you do not want name to instantiate every time an object is instantiated as it is the same everytime, not unique
        System.out.println("in constructor: ");
    }

    public void show()
    {
        System.out.println(brand + " : " + price + " , " + name); 
    }
}

// class loads first then objects are instantiated
// class loader in JVM only loads class once
// this causes static block to be loaded before objects