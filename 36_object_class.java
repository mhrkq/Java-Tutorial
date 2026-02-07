// #58 OBJECT CLASS

class object_class 
{
    public static void main(String[] args) 
    {
        Laptop obj1 = new Laptop();
        obj1.model = "Lenovo Yoga";
        obj1.price = 1000;

        System.out.println(obj1); // this calls the toString() method behind the scenes
        System.out.println(obj1.toString()); // returns class name + @ + hashcode
        // lines 11 and 12 are the same

        Laptop obj2 = new Laptop();
        obj2.model = "Lenovo Yoga";
        obj2.price = 1000;

        boolean result = obj1.equals(obj2);

        System.out.println(result); // will return false as their hashcodes are diff as they are diff objects
    }
}

class Laptop
{
    String model;
    int price;

    public String toString() // this overrides the prebuilt toString method
    {
        return model + " ; " + price;
    }

    public boolean equals(Laptop that) // this overrides the prebuilt equals method, now it will return true
    {
        // if(this.model.equals(that.model) && this.price == that.price)
        //     return true;
        // else
        //     return false;
        return this.model.equals(that.model) && this.price == that.price; // shorter code :)
    }
}

// right click > source action > generate toString()

// right click > source action > generate hashcode() and equals() > select all var you want to compare
// it will generate the equals test for you !!