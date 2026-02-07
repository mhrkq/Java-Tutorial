class assignment_operators {
    public static void main(String[] args) {

        // #9 ASSIGNMENT OPERATORS IN JAVA

        int num1 = 7;
        int num2 = 5;

        int result = num1 + num2;
        int result1 = num1 - num2;
        int result2 = num1 * num2;
        int result3 = num1 / num2;
        System.out.println("Result: " + result);
        System.out.printf("Result 1: %d%n", result1); // %d = print an int, %n = print a new line
        // %n is better than \n because it works correctly on all operating systems
        System.out.format("Result 2: %d%n", result2);
        System.out.println("Result 3: " + result3); // only get quotient and not remainder becauase result is int
        // use double for decimal ans

        int result4 = num1 % num2;
        System.out.println("Result 4: " + result4); // only get remainder and not quotient

        int num3 = 9;
        int num4 = num3 + 2;
        System.out.println("Number 4: " + num4);

        num3 += 20;
        System.out.println(num3);
        num3 -= 30;
        System.out.println(num3);
        num3 *= 3;
        System.out.println(num3);
        num3 ++;
        System.out.println("post increment (-3 ++): " + num3);// post increment
        num3 --;
        System.out.println(num3);
        ++num3;
        System.out.println("pre increment (++ -3): " + num3); // pre increment

        int num5 = 50;
        int result5 = num5++; // fetch the value and then increment, therefore prints 50
        System.out.println(result5);
        int result5a = ++num5;
        System.out.println(result5a); // increment and then fetch the value, therefore 51 + 1 = 52 (num5 is now 51)
        System.out.println(num5);
    }
}
