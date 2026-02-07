// #80 EXCEPTION THROW KEYWORD

class exception_throw_keyword 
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
                throw new ArithmeticException("I do not want to print 0.");
            }
        }
        catch(ArithmeticException e)
        {
            j = 18/1;
            System.out.println("Returning default output: " + j + e);
            // eg trying to connect to primary database but something goes wrong
            // instead, tries to connect to backup database when connection to primary database failed
        }
    }
}

// example 1

// public static void setAge(int age) {
//     if (age < 0) {
//         throw new IllegalArgumentException("Age cannot be negative");
//     }
// }

// public static void main(String[] args) {
//     try {
//         setAge(-1);  // exception thrown here
//     } catch (IllegalArgumentException e) {
//         System.out.println("Caught it: " + e.getMessage());
//     }
// }

// example 2

// public class Main {

//     public static void main(String[] args) {
//         try {
//             runApp();
//         } catch (Exception e) {
//             System.err.println("Unexpected error: " + e.getMessage());
//         }
//     }

//     static void runApp() {
//         try {
//             setAge(-1); // invalid on purpose
//             System.out.println("Age was set successfully!");
//         } catch (IllegalArgumentException e) {
//             System.out.println("Invalid age, try again.");
//         }
//     }

//     static void setAge(int age) {
//         if (age < 0) {
//             throw new IllegalArgumentException("Age cannot be negative");
//         }
//         System.out.println("Setting age to: " + age);
//     }
// }
