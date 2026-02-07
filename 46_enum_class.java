// #70 ENUM CLASS

// enum is a class but cannot be extended

class enum_class 
{
    public static void main(String[] args) 
    {
        Laptope lap = Laptope.Macbook;
        
        System.out.println(lap.getClass().getSuperclass()); // superclass of any enum type is java.lang.Enum

        System.out.println(lap + " : " + lap.getPrice());

        System.out.println("For loop:");
        for (Laptope laps : Laptope.values())
        {
            System.out.println(laps + " : " + laps.getPrice());
        }
    }
}

enum Laptope
{
    Macbook(2000), XPS(2200), Surface, ThinkPad(1800); // since Surface has no price arg, it will instantiate using the default constructor

    private int price;

    private Laptope() 
    {
        price = 500;
    }

    private Laptope(int price) 
    {
        this.price = price;
    }

    public int getPrice() 
    {
        return this.price;
    }

    public void setPrice(int price) 
    {
        this.price = price;
    }
    
}