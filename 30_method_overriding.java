// #52 METHOD OVERRIDING

class method_overriding
{
    public static void main(String[] args) 
    {
        BB obj = new BB();
        obj.show();
        obj.config();
    }
}

class AA
{
    public void show()
    {
        System.out.println("in A show");
    }

    public void config()
    {
        System.out.println("in A config");
    }
}

class BB extends AA
{ 
    public void show()
    {
        System.out.println("in B show");
    }
}