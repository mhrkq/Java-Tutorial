// #47 ANONYMOUS OBJECT

class anonymous_object 
{
    public static void main(String[] args) 
    {
//      int marks = 99;  lines 7 and 8 are the same idea !!
        A obj = new A(); 
        obj.show();

        System.out.println("creating anonymous object");
        // IF A obj = is not written, object will still be created = anonymous object , can never be reused/called again
        new A().show(); // like this
    }
}

class A
{
    public A()
    {
        System.out.println("object created");
    }

    public void show()
    {
        System.out.println("in A show");
    }
}