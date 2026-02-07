class Calculator
{
    int a; // variable
    
    public int add(int n1, int n2) // method/property
    {
        System.out.println("in add");
        int r = n1 + n2;
        return r;
    }
}

class class_and_objects {
    public static void main(String[] args) {
        
        // #21 & #22 CLASS AND OBJECT

        // objects have 2 things : properties and methods

        int num1=4;
        int num2=5;

        // int result = num1 + num2;
        // System.out.println(result);

        Calculator calc = new Calculator(); // class name, then reference variable, then create object ***
        
        int result = calc.add(num1,num2);

        System.out.println(result);



    }
}

