// #60 WRAPPER CLASS

class wrapper_class 
{
    public static void main(String[] args) 
    {
        int num = 7; // no reference, directly holds value of 7 in the stack

        // Integer num1 = num // auto-boxing
        // Integer is a wrapper class: an object that can hold an int
        // creates a new object in the heap using new
        // num1 reference variable stored in the stack, pointin to the object stored in the heap
        Integer num1 = new Integer(num); // boxing: storing a primative value in an object

        // int num2 = num1 // auto-unboxing
        // num2 has no reference, is a primitive int (7), stored in the stack
        // num1.intValue() → extracts the primitive int from the Integer object in the heap
        int num2 = num1.intValue(); // unboxing: changing object to primative value

        System.out.println(num2);

        String str = "12";

        int num3 = Integer.parseInt(str); // parseInt changes str to int
        // primitive int stored in the stack

        System.out.println(num3 * 2);
    }
}
