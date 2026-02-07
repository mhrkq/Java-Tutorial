// #35 MUTABLE VS IMMUTABLE STRING

class mutable_vs_immutable_str 
{
    public static void main(String[] args) 
    {
        String name = "Ted"; // different address in String Constant Pool from s1 and s2
        name = name + " Teddy"; 
        // this does not change the string from Ted to Ted Teddy
        // but instead creates a new object with a new address
        // this new object ("Ted Teddy") is created in the heap, not the SCP
        // the variable name (on the stack, local to main) now points to the new heap object
        System.out.println("hello " + name);

        String s1 = "Hector"; // s1 and s2 are 2 reference variables of the same object, they are not the object, "Hector" is the object, which is stored in the SCP
        String s2 = "Hector"; // both have the same address in the String Constant Pool

        System.out.println(s1 == s2); // returns true

        // these are all immutable strings
        // there is no such thing as mutable string
    }
}
