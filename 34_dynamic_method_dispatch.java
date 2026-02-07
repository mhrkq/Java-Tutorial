// #56 DYNAMIC METHOD DISPATCH

class dynamic_method_dispatch 
{
    public static void main(String[] args) 
    {
    //  BBB obj = new BBB();
        AAA obj = new BBB(); // since BBB extends AAA, BBB is a subclass/subset of AAA
    //  reference of a superclass, and the object of a subclass
        obj.show();

        obj = new AAA(); // creating new object and assigning it to old ref variable !!
        obj.show();

        obj = new CCC();
        obj.show();
    }
}

class AAA
{
    public void show()
    {
        System.out.println("in AAA show");
    }
}

class BBB extends AAA
{
    public void show()
    {
        System.out.println("in BBB show");
    }
}

class CCC extends AAA
{
    public void show()
    {
        System.out.println("in CCC show");
    }
}

// runtime polymorphism