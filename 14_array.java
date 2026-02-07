// #27 NEED FOR AN ARRAY

class array {
    public static void main(String[] args) {
        
        int num [] = {5,6,7};

        int num1 [] = new int[4]; 
        // no values in num1 array, and you declared that the array has 4 slots, all values will be 0 (default value)
        // but in C, it will be random (garbage) values as the elements are uninitialised

        System.out.printf("num[0]: %d%n", num[0]); // returns 5

        num[2] = 10;

        System.out.printf("New num[2]: %d%n", num[2]);

        num1[0] = 1;
        num1[1] = 2;
        num1[2] = 3;
        num1[3] = 4;

        System.out.println("For loop:");
        for (int i=0;i<num1.length;i++)
        {
            // System.out.println(num1[i]);
            System.out.printf("New num[%d]: %d%n", i, num1[i]);
        }
    }
}

// # CREATION OF ARRAY
