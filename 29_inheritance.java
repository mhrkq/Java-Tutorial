// #49 INHERITANCE #50 MULTILEVEL INHERITANCE

class inheritance 
{
    public static void main(String[] args) 
    {
        VeryAdvCalc obj = new VeryAdvCalc();
        int r1 = obj.add(4,5);
        int r2 = obj.sub(11,3);
        int r3 = obj.multi(12,5);
        int r4 = obj.div(130,13);
        double r5 = obj.pow(7,2);

        System.out.println(r1 + " " + r2 + " " + r3 + " " + r4 + " " + r5);
    }
}

class Calc
{
    public int add(int n1, int n2)
    {
        return n1 + n2;
    }

    public int sub(int n1, int n2)
    {
        return n1 -  n2;
    }
}

class AdvCalc extends Calc // inheritance, if no java file still works as long as there is class file
{
    public int multi(int n1, int n2)
    {
        return n1 * n2;
    }

    public int div(int n1, int n2)
    {
        return n1 /  n2;
    }
}

class VeryAdvCalc extends AdvCalc
{
    public double pow(int n1, int n2)
    {
        return Math.pow(n1,n2);
    }
}

// #51 MULTIPLE INHERITANCE

class multiple_inheritance 
{
    public static void main(String[] args) 
    {
        
    }
}

class A
{

}

class B extends A
{
    
}

// class C extends A,B does not work
// {
//      Ambiguity problem: if a class has 2 parents and calls a method that both parents have, which parent to choose?    
// }    so there is no such feature in Java :)