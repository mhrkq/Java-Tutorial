// #82 DUCKING EXCEPTION

// means not handling the exception inside the method itself
// telling the compiler that the method might throw an exception, but you don’t handle it in your method

class ducking_exception 
{
    public static void main(String[] args)  // never use main to throw exceptions
    // JVM calls main, you're asking main to handle the exception
    // JVM will simply stop the execution
    {
        eA obj = new eA();
        try
        {
            obj.show();
        }
        catch (ClassNotFoundException e)
        {
            e.printStackTrace();
        }
    }
}

class eA
{
    static
    {
        System.out.println("Class Loaded");
    }
    
    public void show() throws ClassNotFoundException
    {
        // try
        // {
        //     Class.forName("Demo");
        // }
        // catch(ClassNotFoundException e)
        // {
        //     System.out.println("Not able to find the class ");
        // }
        Class.forName("Demo");
    }
}