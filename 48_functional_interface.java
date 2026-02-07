// #72 FUNCTIONAL INTERFACE

// functional interfaces are interfaces with only one method
// Functional interfaces allow Java to support lambda expressions, so you can write short code and pass behavior like a value

class functional_interface 
{
    public static void main(String[] args) 
    {
        // Aii obj = new Bii();
        // obj.show();

        // using annonymous inner class instead of creating another class (Bii)
        Aii obj = new Aii() // instantiating a class that implements the interface Aii
        {
            public void show()
            {
                System.out.println("showing");
            }
        };
        obj.show();
    }
}

@FunctionalInterface
interface Aii // SAM : single abstract method interface
{
    void show(); // this is public abstract
    // void run(); // this will give an error, as it is a 2nd method
}

// class Bii implements Aii
// {
//     public void show()
//     {
//         System.out.println("showing");
//     }
// }
