// #38 STATIC METHOD

class static_method 
{
    public static void main(String[] args) // use static here so that do not need to creat object of "static_method"
    {
        Mobile obj1 = new Mobile();
        obj1.brand = "Apple";
        obj1.price = 1500;
        Mobile.name = "Smartphone";

        Mobile obj2 = new Mobile();
        obj2.brand = "Samsung";
        obj2.price = 1200;
        Mobile.name = "Smartphone";

        Mobile.name = "Phone";

        obj1.show();
        obj2.show();

        // Mobile.show() does not work as cannot make a static ref to non-static method 
        // (using name of class instead of obj ref var is a static ref)
        Mobile.show1(obj1);
    }
}

class Mobile
{
    String brand;
    int price;
    String network;
    static String name;

    public void show()
    {
        System.out.println(brand + " : " + price + " , " + name); 
    }

    public static void show1(Mobile obj) 
    // add the argument so that the static method knows which obj's var to use when method has non-static var in it
    {
        System.out.println("in static method: " + obj.brand + " : " + obj.price + " , " + name); 
        // cannot use non-static var in static method 
    }                                                                                    
    // because do not know if to take brand and price, fix it with (obj.) in front of non-static var
}
