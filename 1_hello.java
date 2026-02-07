// JAVA TUTORIAL FOR BEGINNERS 2023 
// https://www.youtube.com/watch?v=TEJpeRI_NEo&list=PLsyeobzWxl7pe_IiTfNyr55kwJPWbgxB5&index=11

// java -version
// javac hello.java
// java hello

// class = a blueprint in java where you write your code
// public = method can be access from anywhere
// static = do not need an object to run this method, java can call it directly like: hello.main(...)
// void = the method does not return anything
// main = special method name that java uses as the program starting point

class hello
{
    public static void main(String a[])
    // String a[] = an array of strings
    // most people write: public static void main(String[] args)
    // String a[] = command-line arguments array
    // lets the program receive input when it starts
    {
        int num1 = 3;
        int num2 = 5;
        int result = num1 +num2;
        System.out.println("Hello World");
        System.out.println(num1 + num2);
        System.out.println(result + 7);

        float marks = 6.5f;
        double num3 = 7.23;
        System.out.println(marks + num1);
        System.out.println(marks + num3);

        byte by = 126;
        short sh = 558;
        long lg = 56778; // if any operand is long, result becomes long
        System.out.println(by + sh + lg); // byte and short are promoted to int

        boolean b = true;
        System.out.println(b);

        int num5 = 0b101; // 5
        int num6 = 0x7E; // 126
        int num7 = 10_00_00_000; // 100 million, _ ignored by compiler
        System.out.println(num5 + num6 + num7);

        char c = 'i';
        c++;
        System.out.println(c);
    }
}