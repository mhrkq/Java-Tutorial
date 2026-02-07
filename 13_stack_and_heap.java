// #26 STACK AND HEAP

// VERY IMPORTANT
// local variable are part of a stack, not part of a heap

// STACK
// local variables (inside methods)
// method calls (each method call gets its own “stack frame”)
// reference variables (like calc, which store addresses)

// HEAP
// Objects created using new
// Instance variables inside objects

class Calculator // refer to class and objects java file !!
{
    int num = 5; // this num. an instance variable, is part of heap memory, as it is inside the calculator object created using new

    public int add(int n1, int n2)
    {
        System.out.println("num in object = " + num);
        return n1 + n2;
    }
}


class stack_and_heap
{
    public static void main(String[] args) 
    {
        int data = 10;

        Calculator obj = new Calculator(); // obj is NOT an onject, its a reference variable !! so it is in stack
        // new Calculator() creates an object in the heap memory
        int r1 = obj.add(3, 4);      // when you call obj.add(), you are going from main stack to heap, where the object is
        System.out.printf("Using int add method in Calculator object, r1(in stack): %d", r1);      // r1 is declared inside the main() method, so it is a local variable, so it is in the stack
    }
}