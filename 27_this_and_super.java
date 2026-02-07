// #45 THIS AND SUPER

class this_and_super 
{
    public static void main(String[] args) 
    {
        B obj = new B(5); // when this line is run, super() on line 36 is also run
        // output will be "in A" and "in B int" !!
    }
}

class A extends Object // A is super class, every class in Java extends the Object class, even if you do not write it !!
{
    public A()
    {
        super(); // every constructor has this method, even if you do not write it !!
        System.out.println("in A");
    }

    public A(int n)
    {        
        super();
        System.out.println("in A: int");
    }
}

class B extends A // B is sub class
{
    public B()
    {
        super();
        System.out.println("in B");
    }
    
    public B(int n)
    {        
        super(); // calls the constructor of its super class, which is A in this case, and since there is no parameter, it calls the default instead of the parameterised constructor of the super class
        // super(n); will call the parameterised constructor of the super class
        // this(); calls the constructor of the same class, the default one, in this case, but must be first line in a constructor !!
        // when the default same constructor is called with this(), it will call the constructor in super class, as it has a super() !!
        System.out.println("in B: int");
    }
}

// #46 NAMING CONVENTION

// Camel Casing

// class - Calc : start with capital letter
// constructor - Human()
// variables and methods - marks, show()
// constants - PIE, BRAND

// showMyMarks() - new word starts with capital
// show_my_marks - snake casing, not camel casing