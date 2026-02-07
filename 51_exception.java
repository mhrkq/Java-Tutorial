// #76 EXCEPTION

// Types of Errors:
// Compile time errors
// Runtime errors  -->  Exceptions
// Logical errors

// #77 TRY CATCH BLOCKS

// #78 TRY WITH MULTIPLE CATCH

class exception 
{
    public static void main(String[] args) 
    {
        int i = 0; // change between 9 and 0 to see different error msgs
        int j = 0;

        int nums[] = new int[5];

        try
        {
            j = 18/i; // once an error occurs, the system will immediately jump out of the try block
            System.out.println(nums[1]);
            System.out.println(nums[5]); // out of range !!
        }
        // catch(Exception e) too generic
        // {
        //     System.out.println("Something went wrong.." + e);
        // }
        catch(ArithmeticException e)
        {
            System.out.println("Cannot divide by zero");
        }
        catch(ArrayIndexOutOfBoundsException e)
        {
            System.out.println("Out of array limit");
        }
        catch(Exception e)
        {
            System.out.println("Something went wrong.. " + e);
        }
        // add a generic one at the end to catch any unknown exception that you are not expecting as a failsafe !!

        // when an error occurs, the try block will throw you an object 
        // catch the object by referring it with 'catch(Exception e) { }'

        System.out.println(j);
    }
}

// #79 EXCEPTION HIERACHY IN JAVA

// Exception is a superclass

// Descending order
// Object class
// Throwable class
// Error (cannot handle) and Exception (can handle)
// Eg RuntimeException (unchecked exception) and SQLException (checked exception, compulsory to handle)
// 