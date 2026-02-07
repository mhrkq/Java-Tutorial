// #37 STATIC

class whatisstatic 
{
    public static void main(String[] args) 
    {
        Mobile obj1 = new Mobile();
        obj1.brand = "Apple";
        obj1.price = 1500;
        Mobile.name = "Smartphone"; // can use name of class instead of object ref var as the var name is static

        Mobile obj2 = new Mobile();
        obj2.brand = "Samsung";
        obj2.price = 1200;
        Mobile.name = "Smartphone"; // can use name of class instead of object ref var as the var name is static

        obj1.name = "Phone"; // changing name for obj1 will change it for obj2 too
                             // the yellow wavy line is because object ref var is used instead of name of class
        obj1.show(); // will return "Phone" for name
        obj2.show(); // will return "Phone" for name

    }
}

class Mobile
{
    String brand; // instance variable, as opposed to local variable, which is created inside a method, stored in heap
    int price;
    String network;
    static String name; 
    // static makes the variable common to all objects with the variable
    // a static variable (also called a class variable) belongs to the class itself, not to individual objects
    // there is only one copy of a static variable, shared by all objects of the class

    public void show() // void means that method should not have a return value
    {
        System.out.println(brand + " : " + price + " , " + name); 
    }
}