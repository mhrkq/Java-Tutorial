// #66 #67 MORE ON INTERFACE

// class - class : extends
// class - interface : implements
// interface - interface : extends

class more_interface 
{
    public static void main(String[] args) 
    {
        Aint obj = new Bint();
        obj.show();
        obj.config();
        // obj.shine(); 
        // cannot use shine because even though it is Object Type Bint, 
        // Java thinks that it is type Aint

        // Aint.area = "Tuas"; - returns error as variable in interface is final and cannot be changed

        System.out.println(Aint.area);

        Sun obj1 = new Bint();
        obj1.shine();
        // obj1.show();
        // cannot use show because even though it is Object Type Bint, 
        // Java thinks that it is type Sun
    }
}

// abstract class Aint
// {
//     public abstract void show();
//     public abstract void config();
// }

interface Aint // every method in an interface is public abstract !!
{
    int age = 44;      // variables in an interface are by default public, final and static !!
    String area = "Serangoon";
    
    void show();
    void config();
}

interface Sun
{
    void shine();
}

interface Moon extends Sun
{
    
}

class Bint implements Aint, Moon // a class can implement multiple interfaces, but must have all methods of every interface !!
{

    public void show() 
    {
        System.out.println("in B show");
    }

    public void config() 
    {
        System.out.println("in B config");
    }

    public void shine()
    {
        System.out.println("it's high noon..");
    }
    
}