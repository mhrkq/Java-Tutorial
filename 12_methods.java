// #24 METHODS & #25 METHOD OVERLOADING

class methods  {
    public static void main(String[] args) // main : start of execution
    { 
        Computer obj = new Computer();
        obj.playmusic();
        String str = obj.getmeapen(11);
        System.out.println(str);

        Calculator objc = new Calculator();
        int r1 = objc.add(3, 4);
        System.out.printf("Using int add method: %d%n", r1);
        double r2 = objc.add(3, 4.5, 5);
        System.out.printf("Using double add method: %.2f%n", r2);
    }
}

class Computer 
{
    public void playmusic() // void : not expecting anything to be returned
    {
        System.out.println("music playing");
    }

    public String getmeapen(int cost)
    {
        if(cost >= 10)
            return "here is a pen";
        else
            return "Nothing";
    }
}

class Calculator
{
    public int add(int n1, int n2) // expecting 2 values but give 3 = ok
    {
        return n1 + n2; // expecting 3 values but give 2 = not ok
    }

    public double add(int n1, double n2, int n3)
    // methods with same name but diff parameters count as diff methods, this is called 'method overloading'
    {
        return n1 + n2 + n3; 
    }
}