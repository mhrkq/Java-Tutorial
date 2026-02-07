// #84 TRY WITH RESOURCES

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

class try_with_resources 
{
    public static void main(String[] args) throws NumberFormatException, IOException 
    // do not use main to throw, only this time for simplicity's sake
    {
        int i = 0;
        int j = 0;
        
        try
        {
            j = 18/i;
            System.out.println("Hello World");
        }

        catch(Exception e)
        {
            System.out.println("Something went wrong..");
            System.out.println("Hello World");
        }

        // will be executed irrespective of the exception
        // used when you want to close the resource
        finally
        { // if you do not want to use catch

        }

        int num = 0;

        // declare br outside so that finally block can use it too
        BufferedReader br = null;
        try
        {
            // InputStreamReader in = new InputStreamReader(System.in); // dont need this line
            br = new BufferedReader(new InputStreamReader(System.in));
            num = Integer.parseInt(br.readLine()); // this will show error if do not throw at main
            System.out.println(num);
        }

        finally
        {
            System.out.println("See you");
            br.close();
            // always use finally block to close the resource
        }

        // create object in try( )
        // once the try block has finished executing, the resource will close automatically !!
        try(BufferedReader br1 = new BufferedReader(new InputStreamReader(System.in)))
        {
            num = Integer.parseInt(br1.readLine()); // this will show error if do not throw at main
            System.out.println(num);
        }
        // try with resources - dont have to add finally block
    }
}
