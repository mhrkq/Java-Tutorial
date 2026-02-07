// #68 ENUMS
// #69 IF-ELSE, SWITCH WITH ENUM

class enums 
{
    public static void main(String[] args) 
    {
        // int i = 5;
        Status s = Status.Running;

        System.out.println(s);
        System.out.println(s.ordinal()); // index of "Running" in the Status class, which is 0

        Status[] v = Status.values(); // returns an array
        System.out.println(v[2]);

        for(Status j : v)
        {
            System.out.println(j + " : " +j.ordinal());
        }

        switch (s) {

            case Running:
                System.out.println("All good.");
                break;

            case Failed:
                System.out.println("Try Again.");
                break; 
                
            case Pending:
                System.out.println("Please wait.");
                break; 

            // case Success:
            //     System.out.println("Done.");
            //     break; 
        
            default:
                System.out.println("Done.");
                break;
        }
        
        if (s == Status.Running)
            System.out.println("All good.");
        else if (s == Status.Failed)
            System.out.println("Try Again.");
        else if (s == Status.Pending)
            System.out.println("Please wait.");
        else
            System.out.println("Done.");

    }
}

// special type that represents a fixed set of constants
// type-safe
// constants are public static final
// cannot instantiate using new
// can have fields, constructors, and methods
// can implement interface
enum Status 
{
    Running, Failed, Pending, Success;
}
