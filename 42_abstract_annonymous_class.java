// #64 ABSTRACT AND ANNONYMOUS CLASS

class abstract_annonymous_class 
{
    public static void main(String[] args) 
    {
        // A obj = new B();
        // obj.show();

        Aw obj = new Aw() 
        // use annonymous inner class if you want to implement the abstract class only once
        // the annonymous inner class extends the abstract class since it has implementations of the abstract methods
        // can instantiate an anonymous subclass of it (if you implement all abstract methods) !!
        {
            public void show()
            {
                System.out.println("in New show");
            }

            public void config()
            {
                System.out.println("in New config");
            }

        };
        obj.show();
        obj.config();
    }
}

abstract class Aw
{
    public abstract void show();
    public abstract void config();
}

class Bw extends AbstractMethodError
{
    public void show()
    {
        System.out.println("in B show");
    }
}