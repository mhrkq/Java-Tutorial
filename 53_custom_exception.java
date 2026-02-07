// #81 CUSTOM EXCEPTION

class custom_exception 
{
    public static void main(String[] args) 
    {
        int i = 20;
        int j = 0;

        try
        {
            j = 18/i; // 18/20 returns 0
            if (j==0)
            {
                throw new MyException("This is MY exception.");
            }
        }
        catch(MyException e)
        {
            j = 18/1;
            System.out.println("Returning default output: " + j + " " + e);
        }
        catch(Exception e)
        {
            System.out.println("Something went wrong..");
        }
    }
}

class MyException extends Exception // MyException class that you created is not part of Java, but the Exception class is
{
    public MyException(String string)
    {
        super(string);
    }
}
