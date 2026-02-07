// #74 LAMBDA EXPRESSION WITH RETURN

class lambda_with_return 
{
    public static void main(String[] args) 
    {
        // Aiz obj = new Aiz()
        // {
        //     public int add (int i, int j)
        //     {
        //         return i + j;
        //     }
        // };

        Aiz obj =  (i, j) -> i + j; // need to remove return too !!

        int result = obj.add(5, 8);
        System.out.println(result);
    }
    
}

@FunctionalInterface
interface Aiz
{
    int add(int i, int j);
}

// #75 TYPES OF INTERFACES

// Normal interface - 2 or more methods

// Fuctional interface / SAM - single abstract method

// Marker interface - no methods, used to update something with the compiler
// eg serialisation and deserialisation
// eg saving and loading game
// object in heap memory is saved to hard drive(save) before being destroyed(exit game)
// objects are not allowed to do this, needs permission
// permission given by creating Marker interface