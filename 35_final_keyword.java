// #57 FINAL KEYWORD

// the "final" keyword can be used with variables, methods and classes

class final_keyword 
{
    public static void main(String[] args) 
    {
        final int num = 8; // now the variable "num" cannot be changed
        // num = 9; // will have error

        System.out.println(num);

        EY obj = new EY();
        obj.show();
        obj.addd(5, 6);
    }
}

final class EY
{
    public void show()
    {
        System.out.println("in EY show");
    }

    public void addd(int a, int b)
    {
        System.out.println(a+b);
    }
}

class OY extends EY // because of final(line 20), the EY class cannot be inherited
{
    
}

class Wassap
{
    final public void show()
    {
        System.out.println("in WASSAP show");
    }

    public void addd(int a, int b)
    {
        System.out.println(a+b);
    }
}

class Hi extends Wassap 
{
    public void show() // because of final (line 40), the show method cannot be inherited
    {
        System.out.println("in EY show");
    }
}