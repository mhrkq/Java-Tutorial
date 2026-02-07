// #63 ANNONYMOUS INNER CLASS

class annonymous_inner_class 
{
    public static void main(String[] args) 
    {
        // Ax obj = new Bx(); // more naive method
        Ax obj = new Ax() 
        // this class is created inside the "annonymous_inner_class" class, and it has no name !! 
        // therefore, it is an annonymous class
        {
            public void show()
            {
                System.out.println("in A do new show");
            }
        }; // need ; after the } !!
        obj.show();
    }
}

class Ax
{
    public void show()
    {
        System.out.println("in A show");
    }
}

// what if i want to change the behaviour of the show method?

class Bx extends Ax
    {
        public void show()
        {
        System.out.println("in B show");
        }
    }

// but the new class B is only used once to change the behaviour of the show method, seems like a waste

