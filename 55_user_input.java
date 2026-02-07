// #83 USER INPUT - BUFFEREDREADER AND SCANNER

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.BufferedReader;
import java.util.Scanner;

class user_input 
{
    public static void main(String[] args) throws IOException // do not do this, only this once as it works here, to simplify things
    {
        System.out.print("Enter a number: ");
        // int num = System.in.read(); // gives ASCII value of the input, eg A is 65

        // System.out.println(num);
        // System.out.println(num - 48);

        // only reads one char at a time, means you have to use a loop

        // InputStreamReader in = new InputStreamReader(System.in);
        // BufferedReader bf = new BufferedReader(in);
        // // bufferedreader can take input from keyboard, file, network, ..
        // int num1 = Integer.parseInt(bf.readLine());

        Scanner sc = new Scanner(System.in);
        int num2 = sc.nextInt();
        System.out.printf("The number you entered is: %d%n", num2);

        // bf.close();
        // a good practice, else you are leaking data, when you are using, no one can use it
    }
}

// example

// import java.util.Scanner;

// public class Main {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);

//         System.out.print("Enter your name: ");
//         String name = sc.nextLine();

//         System.out.print("Enter your age: ");
//         int age = sc.nextInt();

//         System.out.println("Hello " + name + ", you are " + age);

//         sc.close();
//     }
// }
